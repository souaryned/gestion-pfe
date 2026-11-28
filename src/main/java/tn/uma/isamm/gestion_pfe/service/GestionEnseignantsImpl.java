package tn.uma.isamm.gestion_pfe.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.uma.isamm.gestion_pfe.dao.EnseignantDAO;
import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.dto.EnseignantForm;
import tn.uma.isamm.gestion_pfe.dto.EnseignantListItem;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;

@Service
public class GestionEnseignantsImpl implements GestionEnseignants {
	private final EnseignantDAO enseignantDAO;
	private final UtilisateurDAO utilisateurDAO;

	public GestionEnseignantsImpl(EnseignantDAO enseignantDAO, UtilisateurDAO utilisateurDAO) {
		super();
		this.enseignantDAO = enseignantDAO;
		this.utilisateurDAO = utilisateurDAO;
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
		Enseignant e = new Enseignant(form.getNom(), form.getPrenom(), form.getEmail(), form.getMotDePasse(),
				form.getMaxPfe());
		enseignantDAO.save(e);
		return true;
	}
}