package tn.uma.isamm.gestion_pfe.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import tn.uma.isamm.gestion_pfe.dto.JourPlanning;

@Service
public class GestionPlanningImpl implements GestionPlanning {
	private final GestionSoutenances gestionSoutenances;

	public GestionPlanningImpl(GestionSoutenances gestionSoutenances) {
		super();
		this.gestionSoutenances = gestionSoutenances;
	}

	@Override
	public LocalDate getLundi(LocalDate date) {
		return date.with(DayOfWeek.MONDAY);
	}

	@Override
	public List<JourPlanning> getSemaine(LocalDate date) {
		LocalDate lundi = getLundi(date);
		List<JourPlanning> semaine = new ArrayList<>();
		for (int i = 0; i < 7; i++) {
			LocalDate jour = lundi.plusDays(i);
			String nom = jour.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.FRENCH);
			semaine.add(new JourPlanning(jour, nom, gestionSoutenances.getSoutenancesDuJour(jour)));
		}
		return semaine;
	}
}
