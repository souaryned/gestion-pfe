package tn.uma.isamm.gestion_pfe.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.dto.AdministrateurForm;
import tn.uma.isamm.gestion_pfe.entities.Role;
import tn.uma.isamm.gestion_pfe.entities.Utilisateur;

@Service
public class GestionAdministrateursImpl implements GestionAdministrateurs {
	private final UtilisateurDAO utilisateurDAO;
	private final PasswordEncoder passwordEncoder;

	public GestionAdministrateursImpl(UtilisateurDAO utilisateurDAO, PasswordEncoder passwordEncoder) {
		super();
		this.utilisateurDAO = utilisateurDAO;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	@Transactional
	public boolean ajouterAdministrateur(AdministrateurForm form) {
		if (utilisateurDAO.existsByEmail(form.getEmail())) {
			return false;
		}
		Utilisateur admin = new Utilisateur(form.getNom(), form.getPrenom(), form.getEmail(),
				passwordEncoder.encode(form.getMotDePasse()), Role.ADMINISTRATEUR);
		utilisateurDAO.save(admin);
		return true;
	}
}
