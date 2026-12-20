package tn.uma.isamm.gestion_pfe.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.uma.isamm.gestion_pfe.dao.EtudiantDAO;
import tn.uma.isamm.gestion_pfe.dto.JuryItem;
import tn.uma.isamm.gestion_pfe.dto.PfeListItem;
import tn.uma.isamm.gestion_pfe.dto.TableauBordEnseignant;
import tn.uma.isamm.gestion_pfe.dto.TableauBordEtudiant;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.dao.EnseignantDAO;
import tn.uma.isamm.gestion_pfe.dao.PfeDAO;
import tn.uma.isamm.gestion_pfe.dao.SoutenanceDAO;
import tn.uma.isamm.gestion_pfe.dto.ChargeEnseignant;
import tn.uma.isamm.gestion_pfe.dto.ResultatItem;
import tn.uma.isamm.gestion_pfe.dto.TableauBordAdmin;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;
import tn.uma.isamm.gestion_pfe.entities.Soutenance;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

@Service
public class GestionTableauBordImpl implements GestionTableauBord {
	
	private final PfeDAO pfeDAO;
	private final EnseignantDAO enseignantDAO;
	private final SoutenanceDAO soutenanceDAO;
	private final EtudiantDAO etudiantDAO;

	public GestionTableauBordImpl(PfeDAO pfeDAO, EnseignantDAO enseignantDAO, SoutenanceDAO soutenanceDAO,
			EtudiantDAO etudiantDAO) {
		super();
		this.pfeDAO = pfeDAO;
		this.enseignantDAO = enseignantDAO;
		this.soutenanceDAO = soutenanceDAO;
		this.etudiantDAO = etudiantDAO;
	}

	@Override
	@Transactional
	public TableauBordAdmin getTableauBordAdmin() {
		long deposes = pfeDAO.countByStatut(StatutPfe.DEPOSE);
		long valides = pfeDAO.countByStatut(StatutPfe.VALIDE);
		long encadres = pfeDAO.countByStatut(StatutPfe.ENCADRE);
		long planifiees = pfeDAO.countByStatut(StatutPfe.SOUTENANCE_PLANIFIEE);
		long soutenus = pfeDAO.countByStatut(StatutPfe.SOUTENU);
		long sansEncadrant = pfeDAO.countByEncadrantIsNull();

		List<ChargeEnseignant> charges = new ArrayList<>();
		for (Enseignant e : enseignantDAO.findAll()) {
			charges.add(new ChargeEnseignant(e.getNom(), e.getPrenom(), e.getMaxPfe(), e.getPfes().size()));
		}

		List<ResultatItem> resultats = new ArrayList<>();
		for (Soutenance s : soutenanceDAO.findByPfeStatut(StatutPfe.SOUTENU)) {
			String etudiants = "";
			for (Etudiant e : s.getPfe().getEtudiants()) {
				etudiants = etudiants + e.getNom() + " " + e.getPrenom() + " ; ";
			}
			resultats.add(new ResultatItem(s.getPfe().getTitre(), etudiants, s.getNote(), s.getMention()));
		}

		return new TableauBordAdmin(deposes, valides, encadres, planifiees, soutenus, sansEncadrant, charges,
				resultats);
	}
	@Override
	@Transactional
	public TableauBordEtudiant getTableauBordEtudiant(String email) {
		Etudiant e = etudiantDAO.findByEmail(email);
		if (e == null) {
			throw new IllegalArgumentException("Étudiant introuvable");
		}
		Pfe pfe = e.getPfe();
		if (pfe == null) {
			return new TableauBordEtudiant(e.getNom(), e.getPrenom(), false, 0, "", null, "", "", false, null, null,
					"");
		}
		String encadrant = "Pas encore d'encadrant";
		if (pfe.getEncadrant() != null) {
			encadrant = pfe.getEncadrant().getNom() + " " + pfe.getEncadrant().getPrenom();
		}
		String binome = "";
		for (Etudiant autre : pfe.getEtudiants()) {
			if (autre.getIdUtilisateur() != e.getIdUtilisateur()) {
				binome = autre.getNom() + " " + autre.getPrenom();
			}
		}
		Soutenance s = soutenanceDAO.findByPfeIdPfe(pfe.getIdPfe());
		if (s == null) {
			return new TableauBordEtudiant(e.getNom(), e.getPrenom(), true, pfe.getIdPfe(), pfe.getTitre(),
					pfe.getStatut(), encadrant, binome, e.isConfirmePfe(), null, null, "");
		}
		return new TableauBordEtudiant(e.getNom(), e.getPrenom(), true, pfe.getIdPfe(), pfe.getTitre(),
				pfe.getStatut(), encadrant, binome, e.isConfirmePfe(), s.getDateSoutenance(), s.getHeure(),
				s.getSalle());
	}

	@Override
	@Transactional
	public TableauBordEnseignant getTableauBordEnseignant(String email) {
		Enseignant ens = enseignantDAO.findByEmail(email);
		if (ens == null) {
			throw new IllegalArgumentException("Enseignant introuvable");
		}
		List<PfeListItem> pfes = new ArrayList<>();
		for (Pfe p : ens.getPfes()) {
			String etudiants = "";
			for (Etudiant e : p.getEtudiants()) {
				etudiants = etudiants + e.getNom() + " " + e.getPrenom() + " ; ";
			}
			pfes.add(new PfeListItem(p.getIdPfe(), p.getTitre(), p.getTechnologies(), p.getEntrepriseAccueil(),
					etudiants, ens.getNom() + " " + ens.getPrenom(), p.getAnneeUniversitaire(), p.getStatut()));
		}
		List<JuryItem> jurys = new ArrayList<>();
		for (Soutenance s : soutenanceDAO.findSoutenancesDuJury(ens.getIdUtilisateur())) {
			String role = "Membre";
			if (s.getEncadrant().getIdUtilisateur() == ens.getIdUtilisateur()) {
				role = "Encadrant";
			} else if (s.getRapporteur().getIdUtilisateur() == ens.getIdUtilisateur()) {
				role = "Rapporteur";
			} else if (s.getPresident().getIdUtilisateur() == ens.getIdUtilisateur()) {
				role = "Président";
			}
			jurys.add(new JuryItem(s.getPfe().getTitre(), s.getDateSoutenance(), s.getHeure(), s.getSalle(), role,
					s.getPfe().getIdPfe(), s.getPfe().getStatut() == StatutPfe.SOUTENU));
		}
		int nb = ens.getPfes().size();
		return new TableauBordEnseignant(ens.getNom(), ens.getPrenom(), ens.getMaxPfe(), nb, ens.getMaxPfe() - nb,
				pfes, jurys);
	}
}