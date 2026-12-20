package tn.uma.isamm.gestion_pfe.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;
import tn.uma.isamm.gestion_pfe.entities.Niveau;

/** Donnees de test : a supprimer avant le rendu final. Mot de passe de tous les comptes : 123456 */
@Component
public class DonneesDemo implements CommandLineRunner {
	private final UtilisateurDAO utilisateurDAO;
	private final PasswordEncoder passwordEncoder;

	public DonneesDemo(UtilisateurDAO utilisateurDAO, PasswordEncoder passwordEncoder) {
		super();
		this.utilisateurDAO = utilisateurDAO;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void run(String... args) {
		if (utilisateurDAO.existsByEmail("ens1@isamm.tn")) {
			return;
		}
		String mdp = passwordEncoder.encode("123456");
		utilisateurDAO.save(new Enseignant("Ben Ali", "Salah", "ens1@isamm.tn", mdp, 2));
		utilisateurDAO.save(new Enseignant("Trabelsi", "Mounir", "ens2@isamm.tn", mdp, 2));
		utilisateurDAO.save(new Enseignant("Gharbi", "Leila", "ens3@isamm.tn", mdp, 1));
		utilisateurDAO.save(new Enseignant("Hamdi", "Nadia", "ens4@isamm.tn", mdp, 1));
		utilisateurDAO.save(new Etudiant("Jlassi", "Amine", "etd1@isamm.tn", mdp, "I001", "Informatique",
				Niveau.INGENIEUR));
		utilisateurDAO.save(new Etudiant("Mejri", "Sarra", "etd2@isamm.tn", mdp, "L001", "Informatique",
				Niveau.LICENCE));
		utilisateurDAO.save(new Etudiant("Zouari", "Yassine", "etd3@isamm.tn", mdp, "L002", "Informatique",
				Niveau.LICENCE));
	}
}
