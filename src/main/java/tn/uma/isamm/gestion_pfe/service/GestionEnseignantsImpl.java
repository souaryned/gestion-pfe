package tn.uma.isamm.gestion_pfe.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import tn.uma.isamm.gestion_pfe.dao.EnseignantDAO;
import tn.uma.isamm.gestion_pfe.dao.SoutenanceDAO;
import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.dto.EnseignantForm;
import tn.uma.isamm.gestion_pfe.dto.EnseignantListItem;
import tn.uma.isamm.gestion_pfe.dto.EnseignantModifForm;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;

@Service
public class GestionEnseignantsImpl implements GestionEnseignants {
	private final EnseignantDAO enseignantDAO;
	private final UtilisateurDAO utilisateurDAO;
	private final SoutenanceDAO soutenanceDAO;
	private final PasswordEncoder passwordEncoder;

	public GestionEnseignantsImpl(EnseignantDAO enseignantDAO, UtilisateurDAO utilisateurDAO,
			SoutenanceDAO soutenanceDAO, PasswordEncoder passwordEncoder) {
		super();
		this.enseignantDAO = enseignantDAO;
		this.utilisateurDAO = utilisateurDAO;
		this.soutenanceDAO = soutenanceDAO;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public List<EnseignantListItem> getAllEnseignants() {
		List<Enseignant> enseignants = enseignantDAO.findAll();
		List<EnseignantListItem> liste = new ArrayList<>();
		for (Enseignant e : enseignants) {
			liste.add(new EnseignantListItem(e.getIdUtilisateur(), e.getNom(), e.getPrenom(), e.getEmail(),
					e.getMaxPfe()));
		}
		return liste;
	}

	@Override
	@Transactional
	public boolean ajouterEnseignant(EnseignantForm form) {
		if (utilisateurDAO.existsByEmail(form.getEmail())) {
			return false;
		}
		Enseignant e = new Enseignant(form.getNom(), form.getPrenom(), form.getEmail(),
				passwordEncoder.encode(form.getMotDePasse()), form.getMaxPfe());
		enseignantDAO.save(e);
		return true;
	}

	@Override
	@Transactional
	public EnseignantModifForm getEnseignantModif(long id) {
		Enseignant e = enseignantDAO.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Enseignant introuvable"));
		EnseignantModifForm form = new EnseignantModifForm();
		form.setIdUtilisateur(e.getIdUtilisateur());
		form.setNom(e.getNom());
		form.setPrenom(e.getPrenom());
		form.setMaxPfe(e.getMaxPfe());
		return form;
	}

	@Override
	@Transactional
	public void modifierEnseignant(EnseignantModifForm form) {
		Enseignant e = enseignantDAO.findById(form.getIdUtilisateur())
				.orElseThrow(() -> new IllegalArgumentException("Enseignant introuvable"));
		if (form.getMaxPfe() < e.getPfes().size()) {
			throw new IllegalStateException(
					"Ce quota est inférieur au nombre de PFE déjà encadrés (" + e.getPfes().size() + ")");
		}
		e.setNom(form.getNom());
		e.setPrenom(form.getPrenom());
		e.setMaxPfe(form.getMaxPfe());
		enseignantDAO.save(e);
	}

	@Override
	@Transactional
	public void supprimerEnseignant(long id) {
		Enseignant e = enseignantDAO.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Enseignant introuvable"));
		if (!e.getPfes().isEmpty()) {
			throw new IllegalStateException("Cet enseignant encadre encore des PFE");
		}
		if (!soutenanceDAO.findSoutenancesDuJury(id).isEmpty()) {
			throw new IllegalStateException("Cet enseignant fait partie d'un jury de soutenance");
		}
		enseignantDAO.delete(e);
	}
}
