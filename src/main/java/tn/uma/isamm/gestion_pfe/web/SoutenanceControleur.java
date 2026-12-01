package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceForm;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.service.GestionEnseignants;
import tn.uma.isamm.gestion_pfe.service.GestionPfe;
import tn.uma.isamm.gestion_pfe.service.GestionSoutenances;

@Controller
@PreAuthorize("hasRole('ADMINISTRATEUR')")
public class SoutenanceControleur {
	private final GestionSoutenances gs;
	private final GestionPfe gp;
	private final GestionEnseignants ge;

	public SoutenanceControleur(GestionSoutenances gs, GestionPfe gp, GestionEnseignants ge) {
		super();
		this.gs = gs;
		this.gp = gp;
		this.ge = ge;
	}

	@GetMapping("/soutenances")
	public String liste(Model model) {
		model.addAttribute("liste", gs.getAllSoutenances());
		return "listSoutenances";
	}

	@GetMapping("/soutenances/planifier")
	public String planifier(Model model) {
		model.addAttribute("sout", new SoutenanceForm());
		chargerListes(model);
		return "formSoutenance";
	}

	@PostMapping("/soutenances/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("sout") SoutenanceForm sout, BindingResult result,
			Model model) {
		if (result.hasErrors()) {
			chargerListes(model);
			return "formSoutenance";
		}
		try {
			gs.planifier(sout);
		} catch (IllegalArgumentException | IllegalStateException e) {
			model.addAttribute("erreur", e.getMessage());
			chargerListes(model);
			return "formSoutenance";
		}
		return "redirect:/soutenances";
	}

	private void chargerListes(Model model) {
		model.addAttribute("pfes", gp.getPfesParStatut(StatutPfe.ENCADRE));
		model.addAttribute("enseignants", ge.getAllEnseignants());
	}
}