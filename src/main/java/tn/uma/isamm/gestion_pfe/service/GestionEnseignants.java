package tn.uma.isamm.gestion_pfe.service;

import java.util.List;

import tn.uma.isamm.gestion_pfe.dto.EnseignantForm;
import tn.uma.isamm.gestion_pfe.dto.EnseignantListItem;

public interface GestionEnseignants {

	public List<EnseignantListItem> getAllEnseignants();

	public boolean ajouterEnseignant(EnseignantForm form);
}