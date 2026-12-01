package tn.uma.isamm.gestion_pfe.dto;

import java.time.LocalDate;

public record ResultatDetail(String titrePfe, String etudiants, LocalDate dateSoutenance, Double note, String mention,
		String remarques) {
}