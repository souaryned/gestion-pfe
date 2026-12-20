package tn.uma.isamm.gestion_pfe.web;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import tn.uma.isamm.gestion_pfe.dto.AdministrateurForm;
import tn.uma.isamm.gestion_pfe.service.GestionAdministrateurs;

@Controller
@PreAuthorize("hasRole('ADMINISTRATEUR')")
public class AdministrateurControleur {

	private final GestionAdministrateurs ga;

	public AdministrateurControleur(GestionAdministrateurs ga) {
		super();
		this.ga = ga;
	}

	@GetMapping("/administrateurs/ajouter")
	public String ajouter(Model model) {
		model.addAttribute("adm", new AdministrateurForm());
		return "formAdministrateur";
	}

	@PostMapping("/administrateurs/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("adm") AdministrateurForm adm, BindingResult result) {
		if (result.hasErrors()) {
			return "formAdministrateur";
		}
		if (!ga.ajouterAdministrateur(adm)) {
			result.rejectValue("email", "email.existe", "Cet email existe déjà");
			return "formAdministrateur";
		}
		return "redirect:/enseignants";
	}
}
