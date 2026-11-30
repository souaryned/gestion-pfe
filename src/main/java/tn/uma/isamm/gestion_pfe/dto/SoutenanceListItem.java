package tn.uma.isamm.gestion_pfe.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record SoutenanceListItem(long idSoutenance, String titrePfe, LocalDate dateSoutenance, LocalTime heure,
		String salle, String encadrant, String rapporteur, String president, String membre) {
}