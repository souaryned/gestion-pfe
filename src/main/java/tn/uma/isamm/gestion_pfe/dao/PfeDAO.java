package tn.uma.isamm.gestion_pfe.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

public interface PfeDAO extends JpaRepository<Pfe, Long> {
	List<Pfe> findByStatut(StatutPfe statut);

	long countByStatut(StatutPfe statut);

	long countByEncadrantIsNull();

	@Query("SELECT DISTINCT p FROM Pfe p JOIN p.etudiants e LEFT JOIN p.encadrant enc"
			+ " WHERE (p.statut = :statut OR :statut IS NULL)"
			+ " AND LOWER(e.filiere) LIKE LOWER(CONCAT('%', :filiere, '%'))"
			+ " AND LOWER(p.entrepriseAccueil) LIKE LOWER(CONCAT('%', :entreprise, '%'))"
			+ " AND (:encadrant = '' OR LOWER(enc.nom) LIKE LOWER(CONCAT('%', :encadrant, '%')))"
			+ " AND LOWER(p.anneeUniversitaire) LIKE LOWER(CONCAT('%', :annee, '%'))")
	Page<Pfe> rechercher(@Param("statut") StatutPfe statut, @Param("filiere") String filiere,
			@Param("entreprise") String entreprise, @Param("encadrant") String encadrant,
			@Param("annee") String annee, Pageable pageable);


	@Query("SELECT p.entrepriseAccueil, COUNT(p) FROM Pfe p GROUP BY p.entrepriseAccueil")
	List<Object[]> compterParEntreprise();
}
