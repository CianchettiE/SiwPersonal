package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.uniroma3.siw.authentication.CustomUserDetails;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.repository.MembroRepository;

/**
 * Controller per collegare/scollegare l'account Google.
 */
@Controller
@RequestMapping("/membro")
public class GoogleLinkController {

    @Autowired
    private MembroRepository membroRepository;

    /**
     * Mostra la pagina per gestire il collegamento Google.
     */
    @GetMapping("/collega-google")
    public String collegaGoogleForm(Model model) {
        Membro membro = getCurrentMembro();
        if (membro == null) {
            return "redirect:/login";
        }
        model.addAttribute("membro", membro);
        model.addAttribute("googleLinked", membro.isGoogleLinked());
        model.addAttribute("googleEmail", membro.getGoogleEmail());
        return "membro/collega-google";
    }

    /**
     * Avvia il processo di collegamento tramite OAuth2.
     * L'utente viene reindirizzato a Google e torna qui dopo l'autorizzazione.
     */
    @GetMapping("/collega-google/callback")
    public String collegaGoogleCallback(RedirectAttributes redirectAttributes) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // Verifica se l'utente è autenticato tramite OAuth2
        if (SecurityContextHolder.getContext().getAuthentication() instanceof OAuth2AuthenticationToken) {
            OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) SecurityContextHolder.getContext()
                    .getAuthentication();
            OAuth2User oauth2User = token.getPrincipal();
            String googleEmail = oauth2User.getAttribute("email");

            // Trova il membro corrente (dovrebbe essere già loggato normalmente)
            // In questo caso usiamo l'email Google per trovarlo
            Membro membro = getCurrentMembro();
            if (membro != null) {
                // Verifica che l'email Google non sia già usata da un altro membro
                if (membroRepository.existsByGoogleEmail(googleEmail)) {
                    redirectAttributes.addFlashAttribute("error",
                            "Questo account Google è già collegato a un altro profilo.");
                    return "redirect:/membro/collega-google";
                }

                // Collega l'account
                membro.setGoogleEmail(googleEmail);
                membroRepository.save(membro);

                redirectAttributes.addFlashAttribute("success",
                        "Account Google collegato con successo! Ora puoi accedere con Google.");
            }
        }

        return "redirect:/membro/collega-google";
    }

    /**
     * Scollega l'account Google.
     */
    @PostMapping("/scollega-google")
    public String scollegaGoogle(RedirectAttributes redirectAttributes) {
        Membro membro = getCurrentMembro();
        if (membro == null) {
            return "redirect:/login";
        }

        if (membro.isGoogleLinked()) {
            membro.setGoogleEmail(null);
            membro.setOauthProvider("LOCAL");
            membroRepository.save(membro);

            redirectAttributes.addFlashAttribute("success",
                    "Account Google scollegato. Usa username e password per accedere.");
        }

        return "redirect:/membro/collega-google";
    }

    /**
     * Collega manualmente inserendo l'email (alternativa semplice).
     * L'utente inserisce la sua email Google e viene collegata direttamente.
     */
    @PostMapping("/collega-google")
    public String collegaGoogleManuale(String googleEmail, RedirectAttributes redirectAttributes) {
        Membro membro = getCurrentMembro();
        if (membro == null) {
            return "redirect:/login";
        }

        // Valida email
        if (googleEmail == null || googleEmail.isBlank() || !googleEmail.contains("@")) {
            redirectAttributes.addFlashAttribute("error", "Inserisci un'email valida.");
            return "redirect:/membro/collega-google";
        }

        // Verifica che non sia già usata
        if (membroRepository.existsByGoogleEmail(googleEmail)) {
            redirectAttributes.addFlashAttribute("error",
                    "Questa email Google è già collegata a un altro account.");
            return "redirect:/membro/collega-google";
        }

        // Collega
        membro.setGoogleEmail(googleEmail);
        membro.setOauthProvider("GOOGLE");
        membroRepository.save(membro);

        redirectAttributes.addFlashAttribute("success",
                "Account Google (" + googleEmail + ") collegato con successo!");

        return "redirect:/membro/collega-google";
    }

    private Membro getCurrentMembro() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof CustomUserDetails) {
            CustomUserDetails userDetails = (CustomUserDetails) principal;
            if (userDetails.getCredentials() != null) {
                return userDetails.getCredentials().getMembro();
            }
        }
        return null;
    }
}
