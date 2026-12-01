package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccueilControleur {

	@GetMapping("/")
	public String accueil() {
		return "accueil";
	}

	@GetMapping("/login")
	public String login() {
		return "login";
	}
}