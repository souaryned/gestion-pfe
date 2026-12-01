package tn.uma.isamm.gestion_pfe.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.uma.isamm.gestion_pfe.entities.Utilisateur;

public interface UtilisateurDAO extends JpaRepository<Utilisateur, Long> {

	boolean existsByEmail(String email);

	Utilisateur findByEmail(String email);
}