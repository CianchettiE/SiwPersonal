package it.uniroma3.siw.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.security.access.AccessDeniedException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Gestisce errori 404 - Pagina non trovata
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(NoHandlerFoundException ex, Model model) {
        model.addAttribute("errorCode", "404");
        model.addAttribute("errorTitle", "Pagina Non Trovata");
        model.addAttribute("errorMessage", "La pagina che stai cercando non esiste o è stata spostata.");
        return "error/error";
    }

    // Gestisce errori di accesso negato (403)
    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String handleAccessDenied(AccessDeniedException ex, Model model) {
        model.addAttribute("errorCode", "403");
        model.addAttribute("errorTitle", "Accesso Negato");
        model.addAttribute("errorMessage", "Non hai i permessi per accedere a questa risorsa.");
        return "error/error";
    }

    // Gestisce tutti gli altri errori generici
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleGenericError(Exception ex, HttpServletRequest request, Model model) {
        model.addAttribute("errorCode", "500");
        model.addAttribute("errorTitle", "Errore del Server");
        model.addAttribute("errorMessage", "Si è verificato un errore interno. Riprova più tardi.");
        model.addAttribute("errorDetails", ex.getMessage());
        return "error/error";
    }

    // Gestisce IllegalArgumentException (input non validi)
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBadRequest(IllegalArgumentException ex, Model model) {
        model.addAttribute("errorCode", "400");
        model.addAttribute("errorTitle", "Richiesta Non Valida");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/error";
    }
}
