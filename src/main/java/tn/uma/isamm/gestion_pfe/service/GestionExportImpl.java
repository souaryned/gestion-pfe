package tn.uma.isamm.gestion_pfe.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.uma.isamm.gestion_pfe.dao.PfeDAO;
import tn.uma.isamm.gestion_pfe.dao.SoutenanceDAO;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.entities.Soutenance;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

@Service
public class GestionExportImpl implements GestionExport {
	private static final String SEPARATEUR = ";";

	private final PfeDAO pfeDAO;
	private final SoutenanceDAO soutenanceDAO;

	public GestionExportImpl(PfeDAO pfeDAO, SoutenanceDAO soutenanceDAO) {
		super();
		this.pfeDAO = pfeDAO;
		this.soutenanceDAO = soutenanceDAO;
	}

	@Override
	@Transactional
	public String exporterAffectations() {
		StringBuilder csv = new StringBuilder();
		csv.append(ligne("Titre", "Entreprise", "Etudiants", "Encadrant", "Statut", "Annee universitaire"));
		for (Pfe p : pfeDAO.findAll()) {
			String encadrant = "";
			if (p.getEncadrant() != null) {
				encadrant = p.getEncadrant().getNom() + " " + p.getEncadrant().getPrenom();
			}
			csv.append(ligne(p.getTitre(), p.getEntrepriseAccueil(), noms(p), encadrant, p.getStatut().name(),
					p.getAnneeUniversitaire()));
		}
		return csv.toString();
	}

	@Override
	@Transactional
	public String exporterResultats() {
		StringBuilder csv = new StringBuilder();
		csv.append(ligne("Titre", "Etudiants", "Date", "Salle", "Note", "Mention", "Remarques"));
		for (Soutenance s : soutenanceDAO.findByPfeStatut(StatutPfe.SOUTENU)) {
			csv.append(ligne(s.getPfe().getTitre(), noms(s.getPfe()), String.valueOf(s.getDateSoutenance()),
					s.getSalle(), String.valueOf(s.getNote()), s.getMention(), s.getRemarques()));
		}
		return csv.toString();
	}

	/** Noms des étudiants d'un PFE séparés par " / " */
	private String noms(Pfe pfe) {
		List<String> noms = new ArrayList<>();
		for (Etudiant e : pfe.getEtudiants()) {
			noms.add(e.getNom() + " " + e.getPrenom());
		}
		return String.join(" / ", noms);
	}

	/** Construit une ligne CSV : chaque valeur entre guillemets, séparée par un point-virgule */
	private String ligne(String... valeurs) {
		List<String> champs = new ArrayList<>();
		for (String v : valeurs) {
			String texte = (v == null) ? "" : v;
			champs.add("\"" + texte.replace("\"", "\"\"") + "\"");
		}
		return String.join(SEPARATEUR, champs) + "\n";
	}
}
