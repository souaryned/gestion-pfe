package tn.uma.isamm.gestion_pfe.web;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.service.GestionPfe;

@Controller
@PreAuthorize("hasRole('ENSEIGNANT')")
public class EncadrementControleur {
	private final GestionPfe gp;

	public EncadrementControleur(GestionPfe gp) {
		super();
		this.gp = gp;
	}

	@GetMapping("/encadrement/sujets")
	public String sujets(Model model) {
		model.addAttribute("liste", gp.getPfesParStatut(StatutPfe.VALIDE));
		return "listPfeDisponibles";
	}

	@PostMapping("/encadrement/choisir")
	public String choisir(@RequestParam("id") long id, Principal principal, RedirectAttributes ra) {
		try {
			gp.choisirSujet(id, principal.getName());
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/encadrement/sujets";
	}

	@GetMapping("/encadrement/mes-pfe")
	public String mesPfe(Principal principal, Model model) {
		model.addAttribute("liste", gp.getPfesEncadres(principal.getName()));
		return "listMesPfe";
	}

	@PostMapping("/encadrement/desister")
	public String desister(@RequestParam("id") long id, Principal principal, RedirectAttributes ra) {
		try {
			gp.seDesister(id, principal.getName());
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/encadrement/mes-pfe";
	}
}