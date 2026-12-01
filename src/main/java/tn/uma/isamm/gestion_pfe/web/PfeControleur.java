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
import java.security.Principal;
import tn.uma.isamm.gestion_pfe.dto.PfeRechercheForm;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;
import tn.uma.isamm.gestion_pfe.service.GestionPfe;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;


@Controller
public class PfeControleur {
	private final GestionPfe gp;

	public PfeControleur(GestionPfe gp) {
		super();
		this.gp = gp;
	}

	@PreAuthorize("hasRole('ETUDIANT')")
	@GetMapping("/pfe/deposer")
	public String deposer(Model model) {
		model.addAttribute("pfe", new PfeForm());
		return "formPfe";
	}

	@PreAuthorize("hasRole('ETUDIANT')")
	@PostMapping("/pfe/deposer/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("pfe") PfeForm pfe, BindingResult result, Model model,
			Principal principal) {
		if (result.hasErrors()) {
			return "formPfe";
		}
		try {
			gp.deposer(pfe, principal.getName());
		} catch (IllegalArgumentException e) {
			model.addAttribute("erreur", e.getMessage());
			return "formPfe";
		}
		return "redirect:/pfe/deposer/succes";
	}

	@PreAuthorize("hasRole('ETUDIANT')")
	@GetMapping("/pfe/deposer/succes")
	public String succes() {
		return "pfeDepose";
	}

	@PreAuthorize("hasRole('ETUDIANT')")
    @GetMapping("/pfe/confirmer")
	public String confirmer() {
		return "formConfirmation";
	}


    @PreAuthorize("hasRole('ETUDIANT')")
	@PostMapping("/pfe/confirmer/enregistrer")
	public String enregistrerConfirmation(Principal principal, Model model) {
		try {
			gp.confirmerBinome(principal.getName());
		} catch (IllegalArgumentException e) {
			model.addAttribute("erreur", e.getMessage());
			return "formConfirmation";
		}
		return "redirect:/pfe/confirmer/succes";
	}

	@PreAuthorize("hasRole('ETUDIANT')")
	@GetMapping("/pfe/confirmer/succes")
	public String succesConfirmation() {
		return "binomeConfirme";
	}

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	@GetMapping("/pfe/a-valider")
	public String aValider(Model model) {
		model.addAttribute("liste", gp.getPfesParStatut(StatutPfe.DEPOSE));
		return "listPfeAValider";
	}

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	@PostMapping("/pfe/valider")
	public String valider(@RequestParam("id") long id, RedirectAttributes ra) {
		try {
			gp.validerSujet(id);
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/pfe/a-valider";
	}
	
	@PreAuthorize("hasAnyRole('ADMINISTRATEUR', 'ENSEIGNANT')")
	@GetMapping("/pfe/recherche")
	public String rechercher(@ModelAttribute("rech") PfeRechercheForm rech, Model model) {
		model.addAttribute("page", gp.rechercher(rech));
		model.addAttribute("statuts", StatutPfe.values());
		return "listPfeRecherche";
	}
}