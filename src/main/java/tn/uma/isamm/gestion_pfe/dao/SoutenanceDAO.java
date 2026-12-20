package tn.uma.isamm.gestion_pfe.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.uma.isamm.gestion_pfe.entities.Soutenance;

public interface SoutenanceDAO extends JpaRepository<Soutenance, Long> {

	boolean existsByDateSoutenanceAndHeureAndSalle(LocalDate dateSoutenance, LocalTime heure, String salle);

	@Query("SELECT COUNT(s) FROM Soutenance s LEFT JOIN s.membre m"
			+ " WHERE s.dateSoutenance = :jour AND s.heure = :heure"
			+ " AND (s.encadrant.idUtilisateur = :id OR s.rapporteur.idUtilisateur = :id"
			+ " OR s.president.idUtilisateur = :id OR m.idUtilisateur = :id)")
	long countConflitsEnseignant(@Param("id") long id, @Param("jour") LocalDate jour,
			@Param("heure") LocalTime heure);

	List<Soutenance> findByPfeStatut(StatutPfe statut);
	Soutenance findByPfeIdPfe(long idPfe);

	@Query("SELECT s FROM Soutenance s LEFT JOIN s.membre m"
			+ " WHERE s.encadrant.idUtilisateur = :id OR s.rapporteur.idUtilisateur = :id"
			+ " OR s.president.idUtilisateur = :id OR m.idUtilisateur = :id")
	List<Soutenance> findSoutenancesDuJury(@Param("id") long id);

	@Query("SELECT s.mention, COUNT(s) FROM Soutenance s WHERE s.mention IS NOT NULL GROUP BY s.mention")
	List<Object[]> compterParMention();

	List<Soutenance> findByDateSoutenanceOrderByHeure(LocalDate dateSoutenance);
}
