package tn.uma.isamm.gestion_pfe.service;

import java.time.LocalDate;
import java.util.List;

import tn.uma.isamm.gestion_pfe.dto.JourPlanning;

public interface GestionPlanning {

	/** Les 7 jours (du lundi au dimanche) de la semaine qui contient la date donnée */
	public List<JourPlanning> getSemaine(LocalDate date);

	/** Le lundi de la semaine qui contient la date donnée */
	public LocalDate getLundi(LocalDate date);
}
