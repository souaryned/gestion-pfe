package tn.uma.isamm.gestion_pfe.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PfeForm {
	@NotBlank(message = "Le titre ne peut pas être vide")
	private String titre;
	@NotBlank(message = "La description ne peut pas être vide")
	private String description;
	@NotBlank(message = "Les technologies ne peuvent pas être vides")
	private String technologies;
	@NotBlank(message = "L'entreprise d'accueil ne peut pas être vide")
	private String entrepriseAccueil;
	private String encadrantProfessionnel;
	@NotBlank(message = "Votre matricule ne peut pas être vide")
	private String matriculeDeposant;
	private String matriculeBinome;
}