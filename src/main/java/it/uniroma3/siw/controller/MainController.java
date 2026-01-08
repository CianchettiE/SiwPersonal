package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import it.uniroma3.siw.authentication.CustomUserDetails;
import it.uniroma3.siw.service.CorsoService;

@Controller
public class MainController {

    @Autowired
    private CorsoService corsoService;

    @GetMapping("/")
    public String index(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        if (userDetails != null) {
            model.addAttribute("userPrincipal", userDetails);
            model.addAttribute("username", userDetails.getName());

            boolean isAdmin = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ADMIN"));
            model.addAttribute("isAdmin", isAdmin);
        }
        return "index";
    }

    @GetMapping("/index")
    public String indexAlias(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        return index(userDetails, model);
    }
}
