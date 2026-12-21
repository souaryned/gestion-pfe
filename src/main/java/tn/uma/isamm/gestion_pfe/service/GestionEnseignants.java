package tn.uma.isamm.gestion_pfe.service;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

import tn.uma.isamm.gestion_pfe.dto.EnseignantForm;
import tn.uma.isamm.gestion_pfe.dto.EnseignantListItem;
import tn.uma.isamm.gestion_pfe.dto.EnseignantModifForm;

@PreAuthorize("hasRole('ADMINISTRATEUR')")
public interface GestionEnseignants {

	public List<EnseignantListItem> getAllEnseignants();

	public boolean ajouterEnseignant(EnseignantForm form);

	public EnseignantModifForm getEnseignantModif(long id);

	public void modifierEnseignant(EnseignantModifForm form);

	public void supprimerEnseignant(long id);
}