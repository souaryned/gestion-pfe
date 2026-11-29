package tn.uma.isamm.gestion_pfe.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue("Etudiant")
public class Etudiant extends Utilisateur {
	@Column(unique = true)
	private String matricule;
	private String filiere;
	@Enumerated(EnumType.STRING)
	private Niveau niveau;

	@ManyToOne
	private Pfe pfe;
	
	private boolean confirmePfe;

	public Etudiant(String nom, String prenom, String email, String motDePasse, String matricule, String filiere,
			Niveau niveau) {
		super(nom, prenom, email, motDePasse, Role.ETUDIANT);
		this.matricule = matricule;
		this.filiere = filiere;
		this.niveau = niveau;
	}

	@Override
	public String toString() {
		return "Etudiant [idUtilisateur=" + getIdUtilisateur() + ", nom=" + getNom() + ", prenom=" + getPrenom()
				+ ", matricule=" + matricule + ", filiere=" + filiere + ", niveau=" + niveau + "]";
	}
}