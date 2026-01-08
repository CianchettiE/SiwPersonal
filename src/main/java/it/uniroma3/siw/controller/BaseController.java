package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ModelAttribute;

import it.uniroma3.siw.authentication.CustomUserDetails;
import it.uniroma3.siw.config.DropdownConfig;
import it.uniroma3.siw.model.Credentials;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.service.CredentialsService;

/**
 * Controller base con funzionalità comuni a tutti i controller.
 * Estendi questa classe per ereditare metodi utili.
 */
public abstract class BaseController {

    @Autowired
    protected DropdownConfig dropdownConfig;

    @Autowired
    protected CredentialsService credentialsService;

    /**
     * Ottiene l'utente corrente autenticato.
     * 
     * @return CustomUserDetails o null se non autenticato
     */
    protected CustomUserDetails getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof CustomUserDetails) {
            return (CustomUserDetails) auth.getPrincipal();
        }
        return null;
    }

    /**
     * Ottiene il Membro corrente.
     * 
     * @return Membro o null se non autenticato
     */
    protected Membro getCurrentMembro() {
        CustomUserDetails user = getCurrentUser();
        if (user != null && user.getCredentials() != null) {
            return user.getCredentials().getMembro();
        }
        return null;
    }

    /**
     * Verifica se l'utente corrente è admin.
     */
    protected boolean isCurrentUserAdmin() {
        CustomUserDetails user = getCurrentUser();
        if (user != null) {
            return user.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ADMIN"));
        }
        return false;
    }

    /**
     * Verifica se l'utente è autenticato.
     */
    protected boolean isAuthenticated() {
        return getCurrentUser() != null;
    }
}
