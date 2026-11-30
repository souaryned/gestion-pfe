package tn.uma.isamm.gestion_pfe.dto;

import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

public record PfeListItem(long idPfe, String titre, String technologies, String entrepriseAccueil, String etudiants,
		String encadrant, String anneeUniversitaire, StatutPfe statut) {
}