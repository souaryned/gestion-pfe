package tn.uma.isamm.gestion_pfe.service;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.entities.Utilisateur;

@Service
public class UtilisateurDetailsService implements UserDetailsService {
	private final UtilisateurDAO utilisateurDAO;

	public UtilisateurDetailsService(UtilisateurDAO utilisateurDAO) {
		super();
		this.utilisateurDAO = utilisateurDAO;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Utilisateur u = utilisateurDAO.findByEmail(email);
		if (u == null) {
			throw new UsernameNotFoundException("Utilisateur introuvable : " + email);
		}
		return new User(u.getEmail(), u.getMotDePasse(),
				List.of(new SimpleGrantedAuthority("ROLE_" + u.getRole().name())));
	}
}