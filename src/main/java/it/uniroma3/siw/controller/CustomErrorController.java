package it.uniroma3.siw.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        Object message = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);

        if (status != null) {
            Integer statusCode = Integer.valueOf(status.toString());

            model.addAttribute("status", statusCode);
            model.addAttribute("message", message);

            if (statusCode == 404) {
                model.addAttribute("error", "Pagina Non Trovata");
                return "error/404";
            } else if (statusCode == 403) {
                model.addAttribute("error", "Accesso Negato");
                return "error/403";
            } else if (statusCode == 500) {
                model.addAttribute("error", "Errore del Server");
            } else if (statusCode == 400) {
                model.addAttribute("error", "Richiesta Non Valida");
            }
        }

        return "error/error";
    }
}
