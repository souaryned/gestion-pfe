package tn.uma.isamm.gestion_pfe.web;

import java.nio.charset.StandardCharsets;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import tn.uma.isamm.gestion_pfe.service.GestionExport;

@Controller
@PreAuthorize("hasRole('ADMINISTRATEUR')")
public class ExportControleur {

	private final GestionExport ge;

	public ExportControleur(GestionExport ge) {
		super();
		this.ge = ge;
	}

	@GetMapping("/admin/export/affectations")
	public ResponseEntity<String> affectations() {
		return csv(ge.exporterAffectations(), "affectations.csv");
	}

	@GetMapping("/admin/export/resultats")
	public ResponseEntity<String> resultats() {
		return csv(ge.exporterResultats(), "resultats.csv");
	}

	/** Réponse HTTP qui déclenche le téléchargement d'un fichier CSV (le BOM \uFEFF permet à Excel de lire les accents) */
	private ResponseEntity<String> csv(String contenu, String nomFichier) {
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nomFichier)
				.contentType(new MediaType("text", "csv", StandardCharsets.UTF_8))
				.body("\uFEFF" + contenu);
	}
}
