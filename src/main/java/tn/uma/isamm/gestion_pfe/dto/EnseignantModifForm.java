package tn.uma.isamm.gestion_pfe.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EnseignantModifForm {
	private long idUtilisateur;
	@NotBlank(message = "Le nom ne peut pas être vide")
	private String nom;
	@NotBlank(message = "Le prénom ne peut pas être vide")
	private String prenom;
	@Min(value = 1, message = "Le nombre maximum de PFE doit être au moins 1")
	private int maxPfe;
}
