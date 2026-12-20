package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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

	@RequestMapping("/403")
	public String accesRefuse() {
		return "error/403";
	}
}
