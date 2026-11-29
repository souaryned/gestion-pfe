package tn.uma.isamm.gestion_pfe.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.uma.isamm.gestion_pfe.dao.EtudiantDAO;
import tn.uma.isamm.gestion_pfe.dao.PfeDAO;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;
import tn.uma.isamm.gestion_pfe.entities.Niveau;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

@Service
public class GestionPfeImpl implements GestionPfe {
	private final PfeDAO pfeDAO;
	private final EtudiantDAO etudiantDAO;

	public GestionPfeImpl(PfeDAO pfeDAO, EtudiantDAO etudiantDAO) {
		super();
		this.pfeDAO = pfeDAO;
		this.etudiantDAO = etudiantDAO;
	}

	@Override
	@Transactional
	public void deposer(PfeForm form) {
		Etudiant deposant = etudiantDAO.findByMatricule(form.getMatriculeDeposant());
		if (deposant == null) {
			throw new IllegalArgumentException("Aucun étudiant avec ce matricule");
		}
		if (deposant.getPfe() != null) {
			throw new IllegalArgumentException("Vous appartenez déjà à un PFE");
		}
		String matriculeBinome = form.getMatriculeBinome();
		boolean binomeVide = matriculeBinome == null || matriculeBinome.isBlank();
		Etudiant binome = null;
		if (deposant.getNiveau() == Niveau.INGENIEUR) {
			if (!binomeVide) {
				throw new IllegalArgumentException("Un étudiant ingénieur dépose son PFE seul");
			}
		} else {
			if (binomeVide) {
				throw new IllegalArgumentException("Un étudiant de licence doit déclarer son binôme");
			}
			if (matriculeBinome.equals(deposant.getMatricule())) {
				throw new IllegalArgumentException("Le binôme doit être un autre étudiant");
			}
			binome = etudiantDAO.findByMatricule(matriculeBinome);
			if (binome == null) {
				throw new IllegalArgumentException("Aucun étudiant avec le matricule du binôme");
			}
			if (binome.getNiveau() != Niveau.LICENCE) {
				throw new IllegalArgumentException("Le binôme doit être un étudiant de licence");
			}
			if (binome.getPfe() != null) {
				throw new IllegalArgumentException("Le binôme appartient déjà à un PFE");
			}
		}
		Pfe pfe = new Pfe(form.getTitre(), form.getDescription(), form.getTechnologies(),
				form.getEntrepriseAccueil(), form.getEncadrantProfessionnel());
		pfe.setStatut(StatutPfe.DEPOSE);
		pfeDAO.save(pfe);
		deposant.setPfe(pfe);
		deposant.setConfirmePfe(true);
		etudiantDAO.save(deposant);
		if (binome != null) {
			binome.setPfe(pfe);
			binome.setConfirmePfe(false);
			etudiantDAO.save(binome);
		}
	}

    	@Override
	@Transactional
	public void confirmerBinome(String matricule) {
		Etudiant e = etudiantDAO.findByMatricule(matricule);
		if (e == null) {
			throw new IllegalArgumentException("Aucun étudiant avec ce matricule");
		}
		if (e.getPfe() == null) {
			throw new IllegalArgumentException("Aucun PFE à confirmer pour cet étudiant");
		}
		if (e.isConfirmePfe()) {
			throw new IllegalArgumentException("Vous avez déjà confirmé ce PFE");
		}
		e.setConfirmePfe(true);
		etudiantDAO.save(e);
	}
}