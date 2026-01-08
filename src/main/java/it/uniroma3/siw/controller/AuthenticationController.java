package it.uniroma3.siw.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller per autenticazione.
 * La registrazione è gestita solo dall'admin in AdminController.
 */
@Controller
public class AuthenticationController {

	@GetMapping("/login")
	public String showLoginForm(Model model) {
		return "auth/login";
	}
}
