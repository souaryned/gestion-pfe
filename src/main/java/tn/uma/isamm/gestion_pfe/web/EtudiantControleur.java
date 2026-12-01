package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import tn.uma.isamm.gestion_pfe.dto.EtudiantForm;
import tn.uma.isamm.gestion_pfe.entities.Niveau;
import tn.uma.isamm.gestion_pfe.service.GestionEtudiants;

@Controller
public class EtudiantControleur {
	private final GestionEtudiants ge;

	public EtudiantControleur(GestionEtudiants ge) {
		super();
		this.ge = ge;
	}

	@GetMapping("/inscription")
	public String inscription(Model model) {
		model.addAttribute("etd", new EtudiantForm());
		model.addAttribute("niveaux", Niveau.values());
		return "formInscription";
	}

	@PostMapping("/inscription/enregistrer")
	public String enregistrer(@Valid @ModelAttribute("etd") EtudiantForm etd, BindingResult result, Model model) {
		if (ge.emailExiste(etd.getEmail())) {
			result.rejectValue("email", "email.existe", "Cet email existe déjà");
		}
		if (ge.matriculeExiste(etd.getMatricule())) {
			result.rejectValue("matricule", "matricule.existe", "Ce matricule existe déjà");
		}
		if (result.hasErrors()) {
			model.addAttribute("niveaux", Niveau.values());
			return "formInscription";
		}
		ge.inscrire(etd);
		return "redirect:/inscription/succes";
	}

	@GetMapping("/inscription/succes")
	public String succes() {
		return "inscriptionReussie";
	}
}