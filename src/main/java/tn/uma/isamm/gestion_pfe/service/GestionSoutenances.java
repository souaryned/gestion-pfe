package tn.uma.isamm.gestion_pfe.service;

import java.util.List;
import tn.uma.isamm.gestion_pfe.dto.ResultatDetail;
import tn.uma.isamm.gestion_pfe.dto.ResultatForm;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceForm;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceListItem;

public interface GestionSoutenances {

	public List<SoutenanceListItem> getAllSoutenances();

	public void planifier(SoutenanceForm form);

	public List<SoutenanceListItem> getSoutenancesParStatutPfe(StatutPfe statut);

	public SoutenanceListItem getSoutenance(long idSoutenance);

	public void saisirResultat(ResultatForm form);

	public ResultatDetail consulterResultat(long idPfe, String email);

	public List<SoutenanceListItem> getSoutenancesDuJour(java.time.LocalDate jour);
}
