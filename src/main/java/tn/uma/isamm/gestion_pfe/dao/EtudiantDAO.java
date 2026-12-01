package tn.uma.isamm.gestion_pfe.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.uma.isamm.gestion_pfe.entities.Etudiant;

public interface EtudiantDAO extends JpaRepository<Etudiant, Long> {

	boolean existsByMatricule(String matricule);

	Etudiant findByMatricule(String matricule);

	Etudiant findByEmail(String email);
}