package tn.uma.isamm.gestion_pfe.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

public interface PfeDAO extends JpaRepository<Pfe, Long> {
	List<Pfe> findByStatut(StatutPfe statut);

}