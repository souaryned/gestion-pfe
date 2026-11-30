package tn.uma.isamm.gestion_pfe.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

@Getter
@Setter
@NoArgsConstructor
public class PfeRechercheForm {
	private StatutPfe statut;
	private String filiere = "";
	private String entreprise = "";
	private String encadrant = "";
	private String annee = "";
	private int page = 0;
	private int taille = 5;
	private String tri = "titre";
	private String ordre = "asc";
}