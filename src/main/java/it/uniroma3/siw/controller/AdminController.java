package it.uniroma3.siw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import it.uniroma3.siw.model.Corso;
import it.uniroma3.siw.model.Credentials;
import it.uniroma3.siw.model.SchedaEsercizio;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.model.SchedaAllenamento;

import it.uniroma3.siw.service.CorsoService;
import it.uniroma3.siw.service.CredentialsService;

import it.uniroma3.siw.service.EsercizioService;
import it.uniroma3.siw.service.SchedaEsercizioService;
import it.uniroma3.siw.service.MembroService;
import it.uniroma3.siw.service.SchedaAllenamentoService;
import it.uniroma3.siw.model.Esercizio;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private MembroService membroService;

    @Autowired
    private SchedaEsercizioService schedaEsercizioService;

    @Autowired
    private EsercizioService esercizioService;

    @Autowired
    private CorsoService corsoService;

    @Autowired
    private SchedaAllenamentoService schedaService;

    @Autowired
    private CredentialsService credentialsService;

    // ==================== DASHBOARD ====================
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totMembri", membroService.findAll().size());
        model.addAttribute("membriAttivi", membroService.findMembriAttivi().size());
        model.addAttribute("abbonatiScaduti", membroService.findAbbonatiScaduti().size());
        model.addAttribute("totCorsi", corsoService.findAll().size());
        return "admin/dashboard";
    }

    // ==================== GESTIONE MEMBRI ====================
    @GetMapping("/membri")
    public String listaMembri(Model model, @RequestParam(required = false) String search) {
        List<Membro> membri;
        if (search != null && !search.isEmpty()) {
            membri = membroService.searchByNome(search);
        } else {
            membri = membroService.findAll();
        }
        model.addAttribute("membri", membri);
        model.addAttribute("search", search);
        return "admin/membri";
    }

    // ==================== REGISTRAZIONE NUOVO MEMBRO (Solo Admin)
    // ====================
    @GetMapping("/membri/nuovo")
    public String nuovoMembroForm(Model model) {
        model.addAttribute("membro", new Membro());
        model.addAttribute("credentials", new Credentials());
        return "admin/membro-form";
    }

    @PostMapping("/membri/nuovo")
    public String registraNuovoMembro(@Valid @ModelAttribute("credentials") Credentials credentials,
            BindingResult credentialsResult,
            @Valid @ModelAttribute("membro") Membro membro,
            BindingResult membroResult,
            @RequestParam(defaultValue = "1") int mesiAbbonamento,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Verifica errori di validazione
        if (credentialsResult.hasErrors() || membroResult.hasErrors()) {
            return "admin/membro-form";
        }

        // Verifica se username già esistente
        if (credentialsService.existsByUsername(credentials.getUsername())) {
            model.addAttribute("usernameError", "Username già in uso");
            return "admin/membro-form";
        }

        // Collega membro e credentials
        credentials.setMembro(membro);

        // Salva con abbonamento
        credentialsService.saveCredentials(credentials);
        membroService.rinnovaAbbonamento(membro, mesiAbbonamento);

        redirectAttributes.addFlashAttribute("success",
                "Membro registrato con successo! Username: " + credentials.getUsername());
        redirectAttributes.addFlashAttribute("generatedCredentials",
                "Username: " + credentials.getUsername());

        return "redirect:/admin/membri";
    }

    @GetMapping("/membri/{id}")
    public String dettaglioMembro(@PathVariable Long id, Model model) {
        Membro membro = membroService.findById(id);
        if (membro == null) {
            return "redirect:/admin/membri";
        }
        model.addAttribute("membro", membro);
        model.addAttribute("schede", schedaService.findByMembro(membro));
        model.addAttribute("corsiDisponibili", corsoService.findAll());
        return "admin/membro-detail";
    }

    @PostMapping("/membri/{id}/rinnova")
    public String rinnovaAbbonamento(@PathVariable Long id,
            @RequestParam int mesi,
            RedirectAttributes redirectAttributes) {
        Membro membro = membroService.findById(id);
        if (membro != null) {
            membroService.rinnovaAbbonamento(membro, mesi);
            redirectAttributes.addFlashAttribute("success",
                    "Abbonamento rinnovato per " + mesi + " mesi");
        }
        return "redirect:/admin/membri/" + id;
    }

    @PostMapping("/membri/{id}/disattiva")
    public String disattivaMembro(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Membro membro = membroService.findById(id);
        if (membro != null) {
            membroService.disattivaMembro(membro);
            redirectAttributes.addFlashAttribute("success", "Membro disattivato");
        }
        return "redirect:/admin/membri/" + id;
    }

    @PostMapping("/membri/{id}/attiva")
    public String attivaMembro(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Membro membro = membroService.findById(id);
        if (membro != null) {
            membroService.attivaMembro(membro);
            redirectAttributes.addFlashAttribute("success", "Membro attivato");
        }
        return "redirect:/admin/membri/" + id;
    }

    // ==================== GESTIONE SCHEDE ====================
    @GetMapping("/membri/{id}/scheda/nuova")
    public String nuovaSchedaForm(@PathVariable Long id, Model model) {
        Membro membro = membroService.findById(id);
        if (membro == null) {
            return "redirect:/admin/membri";
        }
        model.addAttribute("membro", membro);
        model.addAttribute("scheda", new SchedaAllenamento());
        return "admin/scheda-form";
    }

    @PostMapping("/membri/{id}/scheda/nuova")
    public String creaScheda(@PathVariable Long id,
            @ModelAttribute SchedaAllenamento scheda,
            RedirectAttributes redirectAttributes) {
        Membro membro = membroService.findById(id);
        if (membro != null) {
            scheda.setMembro(membro);
            schedaService.save(scheda);
            redirectAttributes.addFlashAttribute("success", "Scheda creata con successo");
        }
        return "redirect:/admin/membri/" + id;
    }

    @GetMapping("/schede/{id}")
    public String dettaglioScheda(@PathVariable Long id, Model model) {
        SchedaAllenamento scheda = schedaService.findById(id);
        if (scheda == null) {
            return "redirect:/admin/membri";
        }
        model.addAttribute("scheda", scheda);
        model.addAttribute("nuovoEsercizio", new SchedaEsercizio());
        model.addAttribute("eserciziCatalog", esercizioService.findAll());

        return "admin/scheda-detail";
    }

    @PostMapping("/schede/{id}/esercizio")
    public String aggiungiEsercizio(@PathVariable Long id,
            @ModelAttribute SchedaEsercizio schedaEsercizio,
            @RequestParam("esercizioId") Long esercizioId,
            RedirectAttributes redirectAttributes) {

        SchedaAllenamento scheda = schedaService.findById(id);
        Esercizio esercizioCatalog = esercizioService.findById(esercizioId);

        if (scheda != null && esercizioCatalog != null) {
            schedaEsercizio.setEsercizio(esercizioCatalog);
            schedaService.addEsercizio(scheda, schedaEsercizio);
            // Note: cascading should save schedaEsercizio, but explicitly saving is safer
            // if cascade is tricky
            // schedaService.save(scheda);
            // In this setup, `schedaService.addEsercizio` updates the list.
            // `schedaService.save(scheda)` (which calls repo.save) will cascade save to
            // schedaEsercizi due to CascadeType.ALL.
            schedaService.save(scheda);

            redirectAttributes.addFlashAttribute("success", "Esercizio aggiunto alla scheda");
        }
        return "redirect:/admin/schede/" + id;
    }

    @PostMapping("/schede/{schedaId}/esercizio/{esercizioId}/elimina")
    public String eliminaEsercizio(@PathVariable Long schedaId,
            @PathVariable Long esercizioId,
            RedirectAttributes redirectAttributes) {

        // esercizioId here is the specific SchedaEsercizio ID
        SchedaEsercizio se = schedaEsercizioService.findById(esercizioId);
        if (se != null) {
            schedaService.removeEsercizio(se);
            schedaService.save(schedaService.findById(schedaId)); // Refresh/Save state
        }

        redirectAttributes.addFlashAttribute("success", "Esercizio eliminato");
        return "redirect:/admin/schede/" + schedaId;
    }

    // ==================== GESTIONE CATALOGO ESERCIZI ====================
    @GetMapping("/esercizi")
    public String listaEsercizi(Model model) {
        model.addAttribute("esercizi", esercizioService.findAll());
        return "admin/esercizi";
    }

    @GetMapping("/esercizi/nuovo")
    public String nuovoEsercizioForm(Model model) {
        model.addAttribute("esercizio", new Esercizio());
        return "admin/esercizio-form";
    }

    @GetMapping("/esercizi/{id}/modifica")
    public String modificaEsercizioForm(@PathVariable Long id, Model model) {
        Esercizio esercizio = esercizioService.findById(id);
        if (esercizio != null) {
            model.addAttribute("esercizio", esercizio);
            return "admin/esercizio-form";
        }
        return "redirect:/admin/esercizi";
    }

    @PostMapping("/esercizi/salva")
    public String salvaEsercizio(@ModelAttribute Esercizio esercizio,
            @RequestParam("image") MultipartFile imageFile,
            @RequestParam("video") MultipartFile videoFile,
            RedirectAttributes redirectAttributes) throws IOException {

        // Handle Image Upload
        if (!imageFile.isEmpty()) {
            String originalName = StringUtils.cleanPath(imageFile.getOriginalFilename());
            String uniqueName = UUID.randomUUID().toString() + "_" + originalName;

            esercizio.setImageUrl(uniqueName);
            saveFile("uploads/", uniqueName, imageFile);
        } else {
            // If updating, keep the old image
            if (esercizio.getId() != null) {
                Esercizio oldEsercizio = esercizioService.findById(esercizio.getId());
                if (oldEsercizio != null) {
                    esercizio.setImageUrl(oldEsercizio.getImageUrl());
                }
            }
        }

        // Handle Video Upload
        if (!videoFile.isEmpty()) {
            String originalName = StringUtils.cleanPath(videoFile.getOriginalFilename());
            String uniqueName = UUID.randomUUID().toString() + "_" + originalName;

            esercizio.setVideoUrl(uniqueName);
            saveFile("uploads/", uniqueName, videoFile);
        } else {
            // If updating, keep the old video
            if (esercizio.getId() != null) {
                Esercizio oldEsercizio = esercizioService.findById(esercizio.getId());
                if (oldEsercizio != null) {
                    esercizio.setVideoUrl(oldEsercizio.getVideoUrl());
                }
            }
        }

        esercizioService.save(esercizio);
        redirectAttributes.addFlashAttribute("success", "Esercizio salvato correttamente");
        return "redirect:/admin/esercizi";
    }

    @PostMapping("/esercizi/{id}/elimina")
    public String eliminaEsercizioCatalogo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        esercizioService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Esercizio eliminato dal catalogo");
        return "redirect:/admin/esercizi";
    }

    // ==================== GESTIONE CORSI ====================
    @GetMapping("/corsi")
    public String listaCorsi(Model model) {
        model.addAttribute("corsi", corsoService.findAll());
        return "admin/corsi";
    }

    @GetMapping("/corsi/nuovo")
    public String nuovoCorsoForm(Model model) {
        model.addAttribute("corso", new Corso());
        return "admin/corso-form";
    }

    @PostMapping("/corsi/nuovo")
    public String creaCorso(@ModelAttribute Corso corso,
            @RequestParam("image") MultipartFile multipartFile,
            RedirectAttributes redirectAttributes) throws IOException {

        if (!multipartFile.isEmpty()) {
            String originalName = StringUtils.cleanPath(multipartFile.getOriginalFilename());
            String uniqueName = UUID.randomUUID().toString() + "_" + originalName;

            corso.setImageUrl(uniqueName);
            saveFile("uploads/", uniqueName, multipartFile);
        }

        Corso savedCorso = corsoService.save(corso);

        redirectAttributes.addFlashAttribute("success", "Corso creato con successo");
        return "redirect:/admin/corsi";
    }

    private void saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        try (var inputStream = multipartFile.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ioe) {
            throw new IOException("Could not save image file: " + fileName, ioe);
        }
    }

    @GetMapping("/corsi/{id}/modifica")
    public String modificaCorsoForm(@PathVariable Long id, Model model) {
        Corso corso = corsoService.findById(id);
        if (corso == null) {
            return "redirect:/admin/corsi";
        }
        model.addAttribute("corso", corso);
        return "admin/corso-form";
    }

    @PostMapping("/corsi/{id}/modifica")
    public String modificaCorso(@PathVariable Long id,
            @ModelAttribute Corso corso,
            @RequestParam("image") MultipartFile multipartFile,
            RedirectAttributes redirectAttributes) throws IOException {

        if (!multipartFile.isEmpty()) {
            String originalName = StringUtils.cleanPath(multipartFile.getOriginalFilename());
            String uniqueName = UUID.randomUUID().toString() + "_" + originalName;

            corso.setImageUrl(uniqueName);
            saveFile("uploads/", uniqueName, multipartFile);
        } else {
            // Keep existing image if no new one is uploaded
            Corso existingCorso = corsoService.findById(id);
            if (existingCorso != null) {
                corso.setImageUrl(existingCorso.getImageUrl());
            }
        }

        corso.setId(id);
        corsoService.save(corso);
        redirectAttributes.addFlashAttribute("success", "Corso modificato con successo");
        return "redirect:/admin/corsi";
    }

    @PostMapping("/corsi/{id}/elimina")
    public String eliminaCorso(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        corsoService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Corso eliminato");
        return "redirect:/admin/corsi";
    }

}
