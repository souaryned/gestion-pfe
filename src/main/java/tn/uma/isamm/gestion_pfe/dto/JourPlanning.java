package tn.uma.isamm.gestion_pfe.dto;

import java.time.LocalDate;
import java.util.List;

/** Un jour du planning avec ses soutenances (triées par heure) */
public record JourPlanning(LocalDate jour, String nomJour, List<SoutenanceListItem> soutenances) {
}
