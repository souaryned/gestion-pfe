package tn.uma.isamm.gestion_pfe.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import tn.uma.isamm.gestion_pfe.dao.EtudiantDAO;
import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.dto.EtudiantForm;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;

@Service
public class GestionEtudiantsImpl implements GestionEtudiants {
	private final EtudiantDAO etudiantDAO;
	private final UtilisateurDAO utilisateurDAO;
	private final PasswordEncoder passwordEncoder;

	public GestionEtudiantsImpl(EtudiantDAO etudiantDAO, UtilisateurDAO utilisateurDAO,
			PasswordEncoder passwordEncoder) {
		super();
		this.etudiantDAO = etudiantDAO;
		this.utilisateurDAO = utilisateurDAO;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public boolean emailExiste(String email) {
		return utilisateurDAO.existsByEmail(email);
	}

	@Override
	public boolean matriculeExiste(String matricule) {
		return etudiantDAO.existsByMatricule(matricule);
	}

	@Override
	@Transactional
	public void inscrire(EtudiantForm form) {
		if (emailExiste(form.getEmail())) {
			throw new IllegalArgumentException("Cet email existe déjà");
		}
		if (matriculeExiste(form.getMatricule())) {
			throw new IllegalArgumentException("Ce matricule existe déjà");
		}
		Etudiant e = new Etudiant(form.getNom(), form.getPrenom(), form.getEmail(),
				passwordEncoder.encode(form.getMotDePasse()), form.getMatricule(), form.getFiliere(),
				form.getNiveau());
		etudiantDAO.save(e);
	}
}