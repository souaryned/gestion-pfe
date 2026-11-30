package tn.uma.isamm.gestion_pfe.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

	public GestionTableauBordImpl(PfeDAO pfeDAO, EnseignantDAO enseignantDAO, SoutenanceDAO soutenanceDAO) {
		super();
		this.pfeDAO = pfeDAO;
		this.enseignantDAO = enseignantDAO;
		this.soutenanceDAO = soutenanceDAO;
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
}