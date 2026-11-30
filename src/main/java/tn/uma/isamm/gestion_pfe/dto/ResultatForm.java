package tn.uma.isamm.gestion_pfe.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ResultatForm {
	@NotNull(message = "La soutenance est obligatoire")
	private Long idSoutenance;
	@NotNull(message = "La note est obligatoire")
	@Min(value = 0, message = "La note doit être positive")
	@Max(value = 20, message = "La note doit être inférieure ou égale à 20")
	private Double note;
	@NotBlank(message = "La mention ne peut pas être vide")
	private String mention;
	private String remarques;
}