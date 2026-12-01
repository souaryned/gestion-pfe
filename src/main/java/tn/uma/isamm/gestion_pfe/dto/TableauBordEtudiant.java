package tn.uma.isamm.gestion_pfe.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

public record TableauBordEtudiant(String nom, String prenom, boolean aUnPfe, long idPfe, String titre,
		StatutPfe statut, String encadrant, String binome, boolean confirme, LocalDate dateSoutenance,
		LocalTime heure, String salle) {
}