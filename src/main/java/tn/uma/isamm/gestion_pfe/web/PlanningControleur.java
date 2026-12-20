package tn.uma.isamm.gestion_pfe.web;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import tn.uma.isamm.gestion_pfe.service.GestionPlanning;

@Controller
@PreAuthorize("hasAnyRole('ADMINISTRATEUR', 'ENSEIGNANT')")
public class PlanningControleur {

	private final GestionPlanning gp;

	public PlanningControleur(GestionPlanning gp) {
		super();
		this.gp = gp;
	}

	@GetMapping("/soutenances/planning")
	public String planning(
			@RequestParam(value = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
			Model model) {
		if (date == null) {
			date = LocalDate.now();
		}
		LocalDate lundi = gp.getLundi(date);
		model.addAttribute("jours", gp.getSemaine(date));
		model.addAttribute("lundi", lundi);
		model.addAttribute("precedente", lundi.minusWeeks(1));
		model.addAttribute("suivante", lundi.plusWeeks(1));
		return "planning";
	}
}
