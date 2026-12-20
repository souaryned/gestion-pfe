package tn.uma.isamm.gestion_pfe.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.uma.isamm.gestion_pfe.dao.EnseignantDAO;
import tn.uma.isamm.gestion_pfe.dao.PfeDAO;
import tn.uma.isamm.gestion_pfe.dao.SoutenanceDAO;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;

@Service
public class GestionStatistiquesImpl implements GestionStatistiques {
	private final PfeDAO pfeDAO;
	private final SoutenanceDAO soutenanceDAO;
	private final EnseignantDAO enseignantDAO;

	public GestionStatistiquesImpl(PfeDAO pfeDAO, SoutenanceDAO soutenanceDAO, EnseignantDAO enseignantDAO) {
		super();
		this.pfeDAO = pfeDAO;
		this.soutenanceDAO = soutenanceDAO;
		this.enseignantDAO = enseignantDAO;
	}

	@Override
	@Transactional
	public Map<String, Long> getRepartitionMentions() {
		return convertir(soutenanceDAO.compterParMention());
	}

	@Override
	@Transactional
	public Map<String, Long> getChargeEncadrement() {
		Map<String, Long> resultat = new LinkedHashMap<>();
		for (Enseignant e : enseignantDAO.findAll()) {
			resultat.put(e.getNom() + " " + e.getPrenom(), (long) e.getPfes().size());
		}
		return resultat;
	}

	@Override
	@Transactional
	public Map<String, Long> getPfeParEntreprise() {
		return convertir(pfeDAO.compterParEntreprise());
	}

	/** Transforme les lignes {libellé, nombre} d'une requête GROUP BY en Map */
	private Map<String, Long> convertir(List<Object[]> lignes) {
		Map<String, Long> resultat = new LinkedHashMap<>();
		for (Object[] ligne : lignes) {
			String libelle = ligne[0] == null ? "Non précisée" : ligne[0].toString();
			resultat.put(libelle, ((Number) ligne[1]).longValue());
		}
		return resultat;
	}
}
