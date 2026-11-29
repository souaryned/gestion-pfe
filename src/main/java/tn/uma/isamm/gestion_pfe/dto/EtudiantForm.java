package tn.uma.isamm.gestion_pfe.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.uma.isamm.gestion_pfe.entities.Niveau;

@Getter
@Setter
@NoArgsConstructor
public class EtudiantForm {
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
	@NotBlank(message = "Le matricule ne peut pas être vide")
	private String matricule;
	@NotBlank(message = "La filière ne peut pas être vide")
	private String filiere;
	@NotNull(message = "Le niveau est obligatoire")
	private Niveau niveau;
}