package tn.uma.isamm.gestion_pfe.web;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import tn.uma.isamm.gestion_pfe.service.GestionStatistiques;

@Controller
@PreAuthorize("hasRole('ADMINISTRATEUR')")
public class StatistiquesControleur {

	private final GestionStatistiques gs;

	public StatistiquesControleur(GestionStatistiques gs) {
		super();
		this.gs = gs;
	}

	@GetMapping("/admin/statistiques")
	public String statistiques(Model model) {
		model.addAttribute("mentions", gs.getRepartitionMentions());
		model.addAttribute("charge", gs.getChargeEncadrement());
		model.addAttribute("entreprises", gs.getPfeParEntreprise());
		return "statistiques";
	}
}
