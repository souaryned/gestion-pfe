package tn.uma.isamm.gestion_pfe.service;

import tn.uma.isamm.gestion_pfe.dto.EtudiantForm;

public interface GestionEtudiants {

	public boolean emailExiste(String email);

	public boolean matriculeExiste(String matricule);

	public void inscrire(EtudiantForm form);
}