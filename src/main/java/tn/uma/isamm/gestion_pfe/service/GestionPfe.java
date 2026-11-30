package tn.uma.isamm.gestion_pfe.service;
import java.util.List;
import org.springframework.data.domain.Page;
import tn.uma.isamm.gestion_pfe.dto.PfeRechercheForm;
import tn.uma.isamm.gestion_pfe.dto.PfeListItem;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;

public interface GestionPfe {

	public void deposer(PfeForm form);

    public void confirmerBinome(String matricule);

    public List<PfeListItem> getPfesParStatut(StatutPfe statut);

	public void validerSujet(long idPfe);

    public void choisirSujet(long idPfe, long idEnseignant);

	public void seDesister(long idPfe, long idEnseignant);

	public List<PfeListItem> getPfesEncadres(long idEnseignant);

	public Page<PfeListItem> rechercher(PfeRechercheForm form);
}