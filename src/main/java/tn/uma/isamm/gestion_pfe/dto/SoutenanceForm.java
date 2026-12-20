package tn.uma.isamm.gestion_pfe.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SoutenanceForm {
	@NotNull(message = "Le PFE est obligatoire")
	private Long idPfe;
	@NotNull(message = "La date est obligatoire")
	@FutureOrPresent(message = "La date de soutenance ne peut pas être dans le passé")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate dateSoutenance;
	@NotNull(message = "L'heure est obligatoire")
	@DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
	private LocalTime heure;
	@NotBlank(message = "La salle ne peut pas être vide")
	private String salle;
	@NotNull(message = "Le rapporteur est obligatoire")
	private Long idRapporteur;
	@NotNull(message = "Le président est obligatoire")
	private Long idPresident;
	private Long idMembre;
}