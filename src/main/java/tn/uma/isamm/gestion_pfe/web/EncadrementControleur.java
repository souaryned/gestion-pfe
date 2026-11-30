package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.service.GestionEnseignants;
import tn.uma.isamm.gestion_pfe.service.GestionPfe;

@Controller
public class EncadrementControleur {
	private final GestionPfe gp;
	private final GestionEnseignants ge;

	public EncadrementControleur(GestionPfe gp, GestionEnseignants ge) {
		super();
		this.gp = gp;
		this.ge = ge;
	}

	@GetMapping("/encadrement/sujets")
	public String sujets(Model model) {
		model.addAttribute("liste", gp.getPfesParStatut(StatutPfe.VALIDE));
		model.addAttribute("enseignants", ge.getAllEnseignants());
		return "listPfeDisponibles";
	}

	@PostMapping("/encadrement/choisir")
	public String choisir(@RequestParam("id") long id, @RequestParam("idEnseignant") long idEnseignant,
			RedirectAttributes ra) {
		try {
			gp.choisirSujet(id, idEnseignant);
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/encadrement/sujets";
	}

	@GetMapping("/encadrement/mes-pfe")
	public String mesPfe(Long idEnseignant, Model model) {
		model.addAttribute("enseignants", ge.getAllEnseignants());
		model.addAttribute("idEnseignant", idEnseignant);
		if (idEnseignant != null) {
			model.addAttribute("liste", gp.getPfesEncadres(idEnseignant));
		}
		return "listMesPfe";
	}

	@PostMapping("/encadrement/desister")
	public String desister(@RequestParam("id") long id, @RequestParam("idEnseignant") long idEnseignant,
			RedirectAttributes ra) {
		try {
			gp.seDesister(id, idEnseignant);
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/encadrement/mes-pfe?idEnseignant=" + idEnseignant;
	}
}