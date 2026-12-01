package tn.uma.isamm.gestion_pfe.service;

import tn.uma.isamm.gestion_pfe.dto.TableauBordAdmin;
import tn.uma.isamm.gestion_pfe.dto.TableauBordEnseignant;
import tn.uma.isamm.gestion_pfe.dto.TableauBordEtudiant;

public interface GestionTableauBord {

	public TableauBordAdmin getTableauBordAdmin();

	public TableauBordEtudiant getTableauBordEtudiant(String email);

	public TableauBordEnseignant getTableauBordEnseignant(String email);
}