package tn.uma.isamm.gestion_pfe.service;

import java.util.Map;

public interface GestionStatistiques {

	/** Nombre de PFE soutenus pour chaque mention */
	public Map<String, Long> getRepartitionMentions();

	/** Nombre de PFE encadrés par chaque enseignant */
	public Map<String, Long> getChargeEncadrement();

	/** Nombre de PFE pour chaque entreprise d'accueil */
	public Map<String, Long> getPfeParEntreprise();
}
