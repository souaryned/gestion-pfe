package tn.uma.isamm.gestion_pfe.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = { "date_soutenance", "heure", "salle" }))
public class Soutenance {
	@Id
	@GeneratedValue
	private long idSoutenance;
	private LocalDate dateSoutenance;
	private LocalTime heure;
	private String salle;
	private Double note;
	private String mention;
	@Column(length = 1000)
	private String remarques;

	@OneToOne
	private Pfe pfe;

	@ManyToOne
	private Enseignant encadrant;

	@ManyToOne
	private Enseignant rapporteur;

	@ManyToOne
	private Enseignant president;

	@ManyToOne
	private Enseignant membre;

	public Soutenance(LocalDate dateSoutenance, LocalTime heure, String salle, Pfe pfe, Enseignant encadrant,
			Enseignant rapporteur, Enseignant president, Enseignant membre) {
		super();
		this.dateSoutenance = dateSoutenance;
		this.heure = heure;
		this.salle = salle;
		this.pfe = pfe;
		this.encadrant = encadrant;
		this.rapporteur = rapporteur;
		this.president = president;
		this.membre = membre;
	}

	@Override
	public String toString() {
		return "Soutenance [idSoutenance=" + idSoutenance + ", dateSoutenance=" + dateSoutenance + ", heure=" + heure
				+ ", salle=" + salle + "]";
	}
}