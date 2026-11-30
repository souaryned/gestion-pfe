package tn.uma.isamm.gestion_pfe.entities;

import java.util.HashSet;
import java.util.Set;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Pfe {
	@Id
	@GeneratedValue
	private long idPfe;
	private String titre;
	@Column(length = 2000)
	private String description;
	private String technologies;
	private String entrepriseAccueil;
	private String encadrantProfessionnel;
	@Enumerated(EnumType.STRING)
	private StatutPfe statut;

	private LocalDate dateLimiteDesistement;
	private String anneeUniversitaire;


	@ManyToOne
	private Enseignant encadrant;

	@OneToMany(mappedBy = "pfe")
	private Set<Etudiant> etudiants = new HashSet<>();

	public Pfe(String titre, String description, String technologies, String entrepriseAccueil,
			String encadrantProfessionnel) {
		super();
		this.titre = titre;
		this.description = description;
		this.technologies = technologies;
		this.entrepriseAccueil = entrepriseAccueil;
		this.encadrantProfessionnel = encadrantProfessionnel;
	}

	@Override
	public String toString() {
		return "Pfe [idPfe=" + idPfe + ", titre=" + titre + ", entrepriseAccueil=" + entrepriseAccueil + ", statut="
				+ statut + "]";
	}
}