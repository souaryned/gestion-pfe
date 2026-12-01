package tn.uma.isamm.gestion_pfe.dto;

import java.util.List;

public record TableauBordEnseignant(String nom, String prenom, int maxPfe, int nbPfe, int placesRestantes,
		List<PfeListItem> pfes, List<JuryItem> jurys) {
}