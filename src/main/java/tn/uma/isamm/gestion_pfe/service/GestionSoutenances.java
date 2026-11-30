package tn.uma.isamm.gestion_pfe.service;

import java.util.List;

import tn.uma.isamm.gestion_pfe.dto.SoutenanceForm;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceListItem;

public interface GestionSoutenances {

	public List<SoutenanceListItem> getAllSoutenances();

	public void planifier(SoutenanceForm form);
}