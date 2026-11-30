package tn.uma.isamm.gestion_pfe.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import tn.uma.isamm.gestion_pfe.service.GestionTableauBord;

@Controller
public class TableauBordControleur {
	private final GestionTableauBord gt;

	public TableauBordControleur(GestionTableauBord gt) {
		super();
		this.gt = gt;
	}

	@GetMapping("/admin/tableau-bord")
	public String tableauBordAdmin(Model model) {
		model.addAttribute("tb", gt.getTableauBordAdmin());
		return "tableauBordAdmin";
	}
}