package it.uniroma3.siw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.uniroma3.siw.authentication.CustomUserDetails;
import it.uniroma3.siw.model.Corso;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.service.CorsoService;
import it.uniroma3.siw.service.MembroService;

/**
 * Controller per la gestione dei corsi.
 * Gestisce la visualizzazione dei corsi disponibili e l'iscrizione dei membri.
 */
@Controller
public class CorsoController extends BaseController {

    @Autowired
    private CorsoService corsoService;

    @Autowired
    private MembroService membroService;

    /**
     * Mostra la lista di tutti i corsi disponibili, con filtro opzionale per
     * livello.
     * 
     * @param model   il model per la vista
     * @param livello filtro opzionale per livello di difficoltà
     * @return nome della vista "corsi"
     */

    @GetMapping("/corsi")
    public String listaCorsi(Model model, @RequestParam(required = false) String livello) {
        List<Corso> corsi;
        if (livello != null && !livello.isEmpty()) {
            corsi = corsoService.findByLivello(livello);
        } else {
            corsi = corsoService.findAll();
        }
        model.addAttribute("corsi", corsi);
        model.addAttribute("livelloSelezionato", livello);
        return "corso/corsi";
    }

    /**
     * Mostra i dettagli di un corso specifico.
     * Verifica anche se l'utente corrente è già iscritto al corso.
     * 
     * @param id    ID del corso
     * @param model il model per la vista
     * @return nome della vista "corso-detail" o redirect se corso non trovato
     */
    @GetMapping("/corsi/{id}")
    public String dettaglioCorso(@PathVariable Long id, Model model) {
        Corso corso = corsoService.findById(id);
        if (corso == null) {
            return "redirect:/corsi";
        }
        model.addAttribute("corso", corso);

        // Check if current user is already enrolled
        Membro currentMembro = getCurrentMembro();
        if (currentMembro != null) {
            // Reload the Membro from database to avoid LazyInitializationException
            Membro membroFromDb = membroService.findById(currentMembro.getId());
            if (membroFromDb != null) {
                boolean isEnrolled = membroFromDb.getCorsi().contains(corso);
                model.addAttribute("isEnrolled", isEnrolled);
            }
        }

        return "corso/corso-detail";
    }

    /**
     * Gestisce l'iscrizione di un membro a un corso.
     * Verifica che l'utente sia autenticato, che il corso esista e sia disponibile,
     * e che il membro non sia già iscritto.
     * 
     * @param id                 ID del corso a cui iscriversi
     * @param redirectAttributes attributi per messaggi flash
     * @return redirect alla pagina del corso con messaggio di successo/errore
     */
    @PostMapping("/corsi/{id}/iscrivi")
    public String iscriviAlCorso(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Membro currentMembro = getCurrentMembro();
        if (currentMembro == null) {
            redirectAttributes.addFlashAttribute("error", "Devi essere autenticato per iscriverti al corso");
            return "redirect:/login";
        }

        // Reload membro from database to avoid LazyInitializationException
        Membro membro = membroService.findById(currentMembro.getId());
        if (membro == null) {
            redirectAttributes.addFlashAttribute("error", "Utente non trovato");
            return "redirect:/login";
        }

        Corso corso = corsoService.findById(id);
        if (corso == null) {
            redirectAttributes.addFlashAttribute("error", "Corso non trovato");
            return "redirect:/corsi";
        }

        if (!corso.isDisponibile()) {
            redirectAttributes.addFlashAttribute("error", "Il corso è al completo");
            return "redirect:/corsi/" + id;
        }

        if (membro.getCorsi().contains(corso)) {
            redirectAttributes.addFlashAttribute("info", "Sei già iscritto a questo corso");
            return "redirect:/corsi/" + id;
        }

        try {
            corsoService.iscriviMembro(corso, membro);
            redirectAttributes.addFlashAttribute("success", "Iscrizione al corso completata con successo!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore durante l'iscrizione: " + e.getMessage());
        }

        return "redirect:/corsi/" + id;
    }
}
