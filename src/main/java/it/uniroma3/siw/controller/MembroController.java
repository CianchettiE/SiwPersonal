package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.uniroma3.siw.authentication.CustomUserDetails;
import it.uniroma3.siw.model.Credentials;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.model.SchedaAllenamento;
import it.uniroma3.siw.repository.CredentialsRepository;
import it.uniroma3.siw.service.CredentialsService;
import it.uniroma3.siw.service.MembroService;
import it.uniroma3.siw.service.SchedaAllenamentoService;

/**
 * Controller per l'area personale del membro.
 * Gestisce dashboard, profilo, corsi, schede e cambio password.
 */
@Controller
@RequestMapping("/membro")
public class MembroController extends BaseController {

	@Autowired
	private MembroService membroService;

	@Autowired
	private CredentialsService credentialsService;

	@Autowired
	private SchedaAllenamentoService schedaService;

	@Autowired
	private CredentialsRepository credentialsRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	/**
	 * Ottiene le credenziali dell'utente corrente.
	 * 
	 * @return Credentials dell'utente o null se non autenticato
	 */
	private Credentials getCurrentCredentials() {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof CustomUserDetails) {
			return ((CustomUserDetails) principal).getCredentials();
		}
		return null;
	}

	/**
	 * Dashboard principale del membro.
	 * Mostra informazioni sull'abbonamento, corsi iscritti e schede attive.
	 * 
	 * @param model il model per la vista
	 * @return nome della vista "membro/dashboard" o redirect al login
	 */
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		Membro currentMembro = getCurrentMembro();
		if (currentMembro == null) {
			return "redirect:/login";
		}

		// Reload membro from database with corsi collection eagerly loaded
		Membro membro = membroService.findByIdWithCorsi(currentMembro.getId());
		if (membro == null) {
			return "redirect:/login";
		}

		model.addAttribute("membro", membro);
		model.addAttribute("schedeAttive", schedaService.findByMembro(membro));
		model.addAttribute("corsiIscritto", membro.getCorsi());
		model.addAttribute("abbonamentoAttivo", membro.isAbbonamentoAttivo());

		// Calcola giorni rimanenti con null-safety
		if (membro.getDataScadenza() != null) {
			long giorni = java.time.temporal.ChronoUnit.DAYS.between(
					java.time.LocalDate.now(), membro.getDataScadenza());
			model.addAttribute("giorniRimanenti", giorni);
		}

		return "membro/dashboard";
	}

	// ==================== PROFILO ====================
	@GetMapping("/profilo")
	public String profilo(Model model) {
		Membro membro = getCurrentMembro();
		if (membro == null) {
			return "redirect:/login";
		}
		model.addAttribute("membro", membro);
		return "membro/profilo";
	}

	// ==================== ABBONAMENTO ====================
	@GetMapping("/abbonamento")
	public String abbonamento(Model model) {
		Membro membro = getCurrentMembro();
		if (membro == null) {
			return "redirect:/login";
		}
		model.addAttribute("membro", membro);
		return "membro/abbonamento";
	}

	// ==================== CORSI ====================
	@GetMapping("/corsi")
	public String corsi(Model model) {
		Membro currentMembro = getCurrentMembro();
		if (currentMembro == null) {
			return "redirect:/login";
		}

		// Reload membro from database with corsi collection eagerly loaded
		Membro membro = membroService.findByIdWithCorsi(currentMembro.getId());
		if (membro == null) {
			return "redirect:/login";
		}

		model.addAttribute("membro", membro);
		model.addAttribute("corsiIscritto", membro.getCorsi());
		return "membro/corsi";
	}

	// ==================== SCHEDE ====================
	// ==================== SCHEDE ====================
	@GetMapping("/schede")
	public String schede(Model model) {
		Membro membro = getCurrentMembro();
		if (membro == null) {
			return "redirect:/login";
		}
		model.addAttribute("membro", membro);
		model.addAttribute("schede", schedaService.findActiveByMembro(membro));
		return "membro/schede";
	}

	@GetMapping("/schede/archivio")
	public String schedePassate(Model model) {
		Membro membro = getCurrentMembro();
		if (membro == null) {
			return "redirect:/login";
		}
		model.addAttribute("membro", membro);
		model.addAttribute("schede", schedaService.findPastByMembro(membro));
		return "membro/archivio-schede";
	}

	@GetMapping("/schede/{id}")
	public String dettaglioSchedaPassata(@PathVariable Long id, Model model) {
		Membro membro = getCurrentMembro();
		if (membro == null) {
			return "redirect:/login";
		}
		SchedaAllenamento scheda = schedaService.findById(id);
		if (scheda == null || !scheda.getMembro().getId().equals(membro.getId())) {
			return "redirect:/membro/schede/archivio";
		}

		model.addAttribute("membro", membro);
		model.addAttribute("scheda", scheda);
		// Reuse member schedule detail view but for a single item
		return "membro/scheda-detail";
	}

	// ==================== CAMBIO PASSWORD ====================
	@GetMapping("/cambio-password")
	public String cambioPasswordForm(Model model) {
		return "membro/cambio-password";
	}

	@PostMapping("/cambio-password")
	public String cambioPassword(@RequestParam String passwordAttuale,
			@RequestParam String nuovaPassword,
			@RequestParam String confermaPassword,
			RedirectAttributes redirectAttributes) {

		Credentials credentials = getCurrentCredentials();
		if (credentials == null) {
			return "redirect:/login";
		}

		// Verifica password attuale
		if (!passwordEncoder.matches(passwordAttuale, credentials.getPassword())) {
			redirectAttributes.addFlashAttribute("error", "La password attuale non è corretta");
			return "redirect:/membro/cambio-password";
		}

		// Verifica che le nuove password corrispondano
		if (!nuovaPassword.equals(confermaPassword)) {
			redirectAttributes.addFlashAttribute("error", "Le nuove password non corrispondono");
			return "redirect:/membro/cambio-password";
		}

		// Verifica lunghezza minima
		if (nuovaPassword.length() < 4) {
			redirectAttributes.addFlashAttribute("error", "La nuova password deve essere di almeno 4 caratteri");
			return "redirect:/membro/cambio-password";
		}

		// Aggiorna la password
		credentials.setPassword(passwordEncoder.encode(nuovaPassword));
		credentialsRepository.save(credentials);

		redirectAttributes.addFlashAttribute("success", "Password cambiata con successo!");
		return "redirect:/membro/dashboard";
	}
}
