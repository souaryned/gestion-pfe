package tn.uma.isamm.gestion_pfe.web;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import tn.uma.isamm.gestion_pfe.service.GestionSoutenances;

@Controller
public class ConsultationResultatControleur {
	private final GestionSoutenances gs;

	public ConsultationResultatControleur(GestionSoutenances gs) {
		super();
		this.gs = gs;
	}

	@PreAuthorize("isAuthenticated()")
	@GetMapping("/resultats/consulter")
	public String consulter(@RequestParam("id") long id, Principal principal, Model model) {
		try {
			model.addAttribute("res", gs.consulterResultat(id, principal.getName()));
		} catch (IllegalArgumentException | IllegalStateException e) {
			model.addAttribute("erreur", e.getMessage());
		}
		return "resultatDetail";
	}
}