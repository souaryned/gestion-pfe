package tn.uma.isamm.gestion_pfe.web;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import tn.uma.isamm.gestion_pfe.dto.ResultatForm;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.service.GestionSoutenances;

@Controller
@PreAuthorize("hasRole('ADMINISTRATEUR')")
public class ResultatControleur {
	private final GestionSoutenances gs;

	public ResultatControleur(GestionSoutenances gs) {
		super();
		this.gs = gs;
	}

	@GetMapping("/resultats/saisir")
	public String liste(Model model) {
		model.addAttribute("liste", gs.getSoutenancesParStatutPfe(StatutPfe.SOUTENANCE_PLANIFIEE));
		return "listResultatsASaisir";
	}

	@GetMapping("/resultats/noter")
	public String noter(@RequestParam("id") long id, Model model, RedirectAttributes ra) {
		try {
			model.addAttribute("soutenance", gs.getSoutenance(id));
		} catch (IllegalArgumentException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
			return "redirect:/resultats/saisir";
		}
		ResultatForm form = new ResultatForm();
		form.setIdSoutenance(id);
		model.addAttribute("res", form);
		return "formResultat";
	}

	@PostMapping("/resultats/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("res") ResultatForm res, BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("soutenance", gs.getSoutenance(res.getIdSoutenance()));
			return "formResultat";
		}
		try {
			gs.saisirResultat(res);
		} catch (IllegalArgumentException | IllegalStateException e) {
			model.addAttribute("erreur", e.getMessage());
			model.addAttribute("soutenance", gs.getSoutenance(res.getIdSoutenance()));
			return "formResultat";
		}
		return "redirect:/resultats/saisir";
	}
}