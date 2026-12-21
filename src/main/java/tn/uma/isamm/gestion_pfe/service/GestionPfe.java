package tn.uma.isamm.gestion_pfe.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import tn.uma.isamm.gestion_pfe.dto.PfeRechercheForm;
import tn.uma.isamm.gestion_pfe.dto.PfeListItem;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;

public interface GestionPfe {

	@PreAuthorize("hasRole('ETUDIANT')")
	public void deposer(PfeForm form, String email);

	@PreAuthorize("hasRole('ETUDIANT')")
	public void confirmerBinome(String email);

	@PreAuthorize("hasAnyRole('ADMINISTRATEUR','ENSEIGNANT')")
	public List<PfeListItem> getPfesParStatut(StatutPfe statut);

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	public void validerSujet(long idPfe);

	@PreAuthorize("hasRole('ENSEIGNANT')")
	public void choisirSujet(long idPfe, String email);

	@PreAuthorize("hasRole('ENSEIGNANT')")
	public void seDesister(long idPfe, String email);

	@PreAuthorize("hasRole('ENSEIGNANT')")
	public List<PfeListItem> getPfesEncadres(String email);

	@PreAuthorize("hasAnyRole('ADMINISTRATEUR','ENSEIGNANT')")
	public Page<PfeListItem> rechercher(PfeRechercheForm form);
}