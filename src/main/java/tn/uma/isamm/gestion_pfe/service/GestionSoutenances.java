package tn.uma.isamm.gestion_pfe.service;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import tn.uma.isamm.gestion_pfe.dto.ResultatDetail;
import tn.uma.isamm.gestion_pfe.dto.ResultatForm;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceForm;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceListItem;

public interface GestionSoutenances {

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	public List<SoutenanceListItem> getAllSoutenances();

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	public void planifier(SoutenanceForm form);

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	public List<SoutenanceListItem> getSoutenancesParStatutPfe(StatutPfe statut);

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	public SoutenanceListItem getSoutenance(long idSoutenance);

	@PreAuthorize("hasRole('ADMINISTRATEUR')")
	public void saisirResultat(ResultatForm form);

	// Pas d'annotation : le contrôle (admin, jury, étudiants du PFE) est fait dans
	// la méthode
	public ResultatDetail consulterResultat(long idPfe, String email);

	@PreAuthorize("hasAnyRole('ADMINISTRATEUR','ENSEIGNANT')")
	public List<SoutenanceListItem> getSoutenancesDuJour(java.time.LocalDate jour);
}