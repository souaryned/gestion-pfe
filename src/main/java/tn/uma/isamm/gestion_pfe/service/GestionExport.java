package tn.uma.isamm.gestion_pfe.service;

public interface GestionExport {

	/** Liste des PFE avec étudiants, encadrant et statut (format CSV) */
	public String exporterAffectations();

	/** Résultats des PFE soutenus (format CSV) */
	public String exporterResultats();
}
