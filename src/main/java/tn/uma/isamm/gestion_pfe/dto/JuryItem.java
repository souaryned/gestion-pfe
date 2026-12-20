package tn.uma.isamm.gestion_pfe.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record JuryItem(String titrePfe, LocalDate dateSoutenance, LocalTime heure, String salle, String role,
		long idPfe, boolean soutenu) {
}