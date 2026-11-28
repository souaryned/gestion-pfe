package tn.uma.isamm.gestion_pfe.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EnseignantForm {
	@NotBlank(message = "Le nom ne peut pas être vide")
	private String nom;
	@NotBlank(message = "Le prénom ne peut pas être vide")
	private String prenom;
	@NotBlank(message = "L'email ne peut pas être vide")
	@Email(message = "Email invalide")
	private String email;
	@NotBlank(message = "Le mot de passe ne peut pas être vide")
	@Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
	private String motDePasse;
	@Min(value = 1, message = "Le nombre maximum de PFE doit être au moins 1")
	private int maxPfe;
}