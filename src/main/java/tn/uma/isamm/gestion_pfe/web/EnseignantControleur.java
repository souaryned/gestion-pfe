package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import tn.uma.isamm.gestion_pfe.dto.EnseignantForm;
import tn.uma.isamm.gestion_pfe.dto.EnseignantModifForm;
import tn.uma.isamm.gestion_pfe.service.GestionEnseignants;

@Controller
@PreAuthorize("hasRole('ADMINISTRATEUR')")
public class EnseignantControleur {

	private final GestionEnseignants ge;

	public EnseignantControleur(GestionEnseignants ge) {
		super();
		this.ge = ge;
	}

	@GetMapping("/enseignants")
	public String liste(Model model) {
		model.addAttribute("liste", ge.getAllEnseignants());
		return "listEnseignants";
	}

	@GetMapping("/enseignants/ajouter")
	public String ajouter(Model model) {
		model.addAttribute("ens", new EnseignantForm());
		return "formEnseignant";
	}

	@PostMapping("/enseignants/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("ens") EnseignantForm ens, BindingResult result) {
		if (result.hasErrors()) {
			return "formEnseignant";
		}
		if (!ge.ajouterEnseignant(ens)) {
			result.rejectValue("email", "email.existe", "Cet email existe déjà");
			return "formEnseignant";
		}
		return "redirect:/enseignants";
	}

	@GetMapping("/enseignants/modifier")
	public String modifier(@RequestParam("id") long id, Model model, RedirectAttributes ra) {
		try {
			model.addAttribute("ens", ge.getEnseignantModif(id));
		} catch (IllegalArgumentException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
			return "redirect:/enseignants";
		}
		return "formModifEnseignant";
	}

	@PostMapping("/enseignants/modifier/enregistrer")
	public String enregistrerModif(@Valid @ModelAttribute("ens") EnseignantModifForm ens, BindingResult result,
			Model model) {
		if (result.hasErrors()) {
			return "formModifEnseignant";
		}
		try {
			ge.modifierEnseignant(ens);
		} catch (IllegalArgumentException | IllegalStateException e) {
			model.addAttribute("erreur", e.getMessage());
			return "formModifEnseignant";
		}
		return "redirect:/enseignants";
	}

	@PostMapping("/enseignants/supprimer")
	public String supprimer(@RequestParam("id") long id, RedirectAttributes ra) {
		try {
			ge.supprimerEnseignant(id);
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/enseignants";
	}
}
