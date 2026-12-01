package tn.uma.isamm.gestion_pfe.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.uma.isamm.gestion_pfe.entities.Enseignant;

public interface EnseignantDAO extends JpaRepository<Enseignant, Long> {

	Enseignant findByEmail(String email);
}