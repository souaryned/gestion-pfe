package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;
import tn.uma.isamm.gestion_pfe.service.GestionPfe;

@Controller
public class PfeControleur {
	private final GestionPfe gp;

	public PfeControleur(GestionPfe gp) {
		super();
		this.gp = gp;
	}

	@GetMapping("/pfe/deposer")
	public String deposer(Model model) {
		model.addAttribute("pfe", new PfeForm());
		return "formPfe";
	}

	@PostMapping("/pfe/deposer/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("pfe") PfeForm pfe, BindingResult result, Model model) {
		if (result.hasErrors()) {
			return "formPfe";
		}
		try {
			gp.deposer(pfe);
		} catch (IllegalArgumentException e) {
			model.addAttribute("erreur", e.getMessage());
			return "formPfe";
		}
		return "redirect:/pfe/deposer/succes";
	}

	@GetMapping("/pfe/deposer/succes")
	public String succes() {
		return "pfeDepose";
	}
}