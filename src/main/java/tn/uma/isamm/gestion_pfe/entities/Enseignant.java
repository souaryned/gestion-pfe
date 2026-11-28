package tn.uma.isamm.gestion_pfe.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue("Enseignant")
public class Enseignant extends Utilisateur {
	private int maxPfe;

	@OneToMany(mappedBy = "encadrant")
	private Set<Pfe> pfes = new HashSet<>();

	public Enseignant(String nom, String prenom, String email, String motDePasse, int maxPfe) {
		super(nom, prenom, email, motDePasse, Role.ENSEIGNANT);
		this.maxPfe = maxPfe;
	}

	@Override
	public String toString() {
		return "Enseignant [idUtilisateur=" + getIdUtilisateur() + ", nom=" + getNom() + ", prenom=" + getPrenom()
				+ ", maxPfe=" + maxPfe + "]";
	}
}