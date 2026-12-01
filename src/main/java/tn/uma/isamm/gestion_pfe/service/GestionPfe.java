package tn.uma.isamm.gestion_pfe.service;
import java.util.List;
import org.springframework.data.domain.Page;
import tn.uma.isamm.gestion_pfe.dto.PfeRechercheForm;
import tn.uma.isamm.gestion_pfe.dto.PfeListItem;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;

public interface GestionPfe {

	public void deposer(PfeForm form, String email);

	public void confirmerBinome(String email);

    public List<PfeListItem> getPfesParStatut(StatutPfe statut);

	public void validerSujet(long idPfe);

	public void choisirSujet(long idPfe, String email);

	public void seDesister(long idPfe, String email);

	public List<PfeListItem> getPfesEncadres(String email);
	
	public Page<PfeListItem> rechercher(PfeRechercheForm form);
}