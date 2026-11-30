package tn.uma.isamm.gestion_pfe.dto;

import java.util.List;

public record TableauBordAdmin(long deposes, long valides, long encadres, long soutenancesPlanifiees, long soutenus,
		long sansEncadrant, List<ChargeEnseignant> charges, List<ResultatItem> resultats) {
}