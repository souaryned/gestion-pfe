package tn.uma.isamm.gestion_pfe.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.entities.Role;
import tn.uma.isamm.gestion_pfe.entities.Utilisateur;

@Component
public class InitialisationAdmin implements CommandLineRunner {
	private final UtilisateurDAO utilisateurDAO;
	private final PasswordEncoder passwordEncoder;

	public InitialisationAdmin(UtilisateurDAO utilisateurDAO, PasswordEncoder passwordEncoder) {
		super();
		this.utilisateurDAO = utilisateurDAO;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void run(String... args) {
		if (!utilisateurDAO.existsByEmail("admin@isamm.tn")) {
			Utilisateur admin = new Utilisateur("Admin", "Principal", "admin@isamm.tn",
					passwordEncoder.encode("admin123"), Role.ADMINISTRATEUR);
			utilisateurDAO.save(admin);
		}
	}
}