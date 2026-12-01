package tn.uma.isamm.gestion_pfe.web;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import tn.uma.isamm.gestion_pfe.service.GestionTableauBord;

@Controller
public class TableauBordControleur {
	private final GestionTableauBord gt;

	public TableauBordControleur(GestionTableauBord gt) {
		super();
		this.gt = gt;
	}

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	@GetMapping("/admin/tableau-bord")
	public String tableauBordAdmin(Model model) {
		model.addAttribute("tb", gt.getTableauBordAdmin());
		return "tableauBordAdmin";
	}

	@PreAuthorize("hasRole('ETUDIANT')")
	@GetMapping("/etudiant/tableau-bord")
	public String tableauBordEtudiant(Principal principal, Model model) {
		model.addAttribute("tb", gt.getTableauBordEtudiant(principal.getName()));
		return "tableauBordEtudiant";
	}

	@PreAuthorize("hasRole('ENSEIGNANT')")
	@GetMapping("/enseignant/tableau-bord")
	public String tableauBordEnseignant(Principal principal, Model model) {
		model.addAttribute("tb", gt.getTableauBordEnseignant(principal.getName()));
		return "tableauBordEnseignant";
	}
}