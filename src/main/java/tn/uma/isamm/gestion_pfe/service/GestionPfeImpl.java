package tn.uma.isamm.gestion_pfe.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import tn.uma.isamm.gestion_pfe.dto.PfeRechercheForm;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import tn.uma.isamm.gestion_pfe.dao.EnseignantDAO;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;
import tn.uma.isamm.gestion_pfe.dto.PfeListItem;
import tn.uma.isamm.gestion_pfe.dao.EtudiantDAO;
import tn.uma.isamm.gestion_pfe.dao.PfeDAO;
import tn.uma.isamm.gestion_pfe.dto.PfeForm;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;
import tn.uma.isamm.gestion_pfe.entities.Niveau;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;

@Service
public class GestionPfeImpl implements GestionPfe {
	private final PfeDAO pfeDAO;
	private final EtudiantDAO etudiantDAO;
	private final EnseignantDAO enseignantDAO;

	public GestionPfeImpl(PfeDAO pfeDAO, EtudiantDAO etudiantDAO, EnseignantDAO enseignantDAO) {
		super();
		this.pfeDAO = pfeDAO;
		this.etudiantDAO = etudiantDAO;
		this.enseignantDAO = enseignantDAO;
	}

	@Override
	@Transactional
	public void deposer(PfeForm form, String email) {
		Etudiant deposant = etudiantDAO.findByEmail(email);
		if (deposant == null) {
			throw new IllegalArgumentException("Étudiant introuvable");
		}
		if (deposant.getPfe() != null) {
			throw new IllegalArgumentException("Vous appartenez déjà à un PFE");
		}
		String matriculeBinome = form.getMatriculeBinome();
		boolean binomeVide = matriculeBinome == null || matriculeBinome.isBlank();
		Etudiant binome = null;
		if (deposant.getNiveau() == Niveau.INGENIEUR) {
			if (!binomeVide) {
				throw new IllegalArgumentException("Un étudiant ingénieur dépose son PFE seul");
			}
		} else {
			if (binomeVide) {
				throw new IllegalArgumentException("Un étudiant de licence doit déclarer son binôme");
			}
			if (matriculeBinome.equals(deposant.getMatricule())) {
				throw new IllegalArgumentException("Le binôme doit être un autre étudiant");
			}
			binome = etudiantDAO.findByMatricule(matriculeBinome);
			if (binome == null) {
				throw new IllegalArgumentException("Aucun étudiant avec le matricule du binôme");
			}
			if (binome.getNiveau() != Niveau.LICENCE) {
				throw new IllegalArgumentException("Le binôme doit être un étudiant de licence");
			}
			if (binome.getPfe() != null) {
				throw new IllegalArgumentException("Le binôme appartient déjà à un PFE");
			}
		}
		Pfe pfe = new Pfe(form.getTitre(), form.getDescription(), form.getTechnologies(),
				form.getEntrepriseAccueil(), form.getEncadrantProfessionnel());
		pfe.setStatut(StatutPfe.DEPOSE);
		pfe.setAnneeUniversitaire(calculerAnneeUniversitaire());
		pfeDAO.save(pfe);
		deposant.setPfe(pfe);
		deposant.setConfirmePfe(true);
		etudiantDAO.save(deposant);
		if (binome != null) {
			binome.setPfe(pfe);
			binome.setConfirmePfe(false);
			etudiantDAO.save(binome);
		}
	}

    @Override
	@Transactional
	public void confirmerBinome(String email) {
		Etudiant e = etudiantDAO.findByEmail(email);
		if (e == null) {
			throw new IllegalArgumentException("Étudiant introuvable");
		}
		if (e.getPfe() == null) {
			throw new IllegalArgumentException("Aucun PFE à confirmer pour vous");
		}
		if (e.isConfirmePfe()) {
			throw new IllegalArgumentException("Vous avez déjà confirmé ce PFE");
		}
		e.setConfirmePfe(true);
		etudiantDAO.save(e);
	}

	@Override
	@Transactional
	public List<PfeListItem> getPfesParStatut(StatutPfe statut) {
		List<Pfe> pfes = pfeDAO.findByStatut(statut);
		List<PfeListItem> liste = new ArrayList<>();
		for (Pfe p : pfes) {
			liste.add(convertir(p));
		}
		return liste;
	}

	@Override
	@Transactional
	public void validerSujet(long idPfe) {
		Pfe pfe = pfeDAO.findById(idPfe).orElseThrow(() -> new IllegalArgumentException("PFE introuvable"));
		switch (pfe.getStatut()) {
		case DEPOSE:
			break;
		case VALIDE:
			throw new IllegalStateException("Ce sujet est déjà validé");
		default:
			throw new IllegalStateException("Transition impossible depuis le statut " + pfe.getStatut());
		}
		for (Etudiant e : pfe.getEtudiants()) {
			if (!e.isConfirmePfe()) {
				throw new IllegalStateException("Le binôme n'a pas encore confirmé sa participation");
			}
		}
		pfe.setStatut(StatutPfe.VALIDE);
		pfeDAO.save(pfe);
	}

		private PfeListItem convertir(Pfe p) {
		String etudiants = "";
		for (Etudiant e : p.getEtudiants()) {
			etudiants = etudiants + e.getNom() + " " + e.getPrenom() + " ; ";
		}
		String encadrant = "";
		if (p.getEncadrant() != null) {
			encadrant = p.getEncadrant().getNom() + " " + p.getEncadrant().getPrenom();
		}
		return new PfeListItem(p.getIdPfe(), p.getTitre(), p.getTechnologies(), p.getEntrepriseAccueil(), etudiants,
				encadrant, p.getAnneeUniversitaire(), p.getStatut());
	}

	private String calculerAnneeUniversitaire() {
		LocalDate aujourdhui = LocalDate.now();
		int annee = aujourdhui.getYear();
		if (aujourdhui.getMonthValue() >= 9) {
			return annee + "/" + (annee + 1);
		}
		return (annee - 1) + "/" + annee;
	}

	@Override
	@Transactional
	public Page<PfeListItem> rechercher(PfeRechercheForm form) {
		String propriete;
		switch (form.getTri()) {
		case "entreprise":
			propriete = "entrepriseAccueil";
			break;
		case "statut":
			propriete = "statut";
			break;
		case "annee":
			propriete = "anneeUniversitaire";
			break;
		default:
			propriete = "titre";
		}
		Sort sort = Sort.by(propriete);
		if ("desc".equals(form.getOrdre())) {
			sort = sort.descending();
		}
		int page = Math.max(form.getPage(), 0);
		int taille = Math.min(Math.max(form.getTaille(), 1), 50);
		Pageable pageable = PageRequest.of(page, taille, sort);
		Page<Pfe> resultat = pfeDAO.rechercher(form.getStatut(), form.getFiliere(), form.getEntreprise(),
				form.getEncadrant(), form.getAnnee(), pageable);
		List<PfeListItem> liste = new ArrayList<>();
		for (Pfe p : resultat.getContent()) {
			liste.add(convertir(p));
		}
		return new PageImpl<>(liste, pageable, resultat.getTotalElements());
	}
		@Override
	@Transactional
	public void choisirSujet(long idPfe, String email) {
		Pfe pfe = pfeDAO.findById(idPfe).orElseThrow(() -> new IllegalArgumentException("PFE introuvable"));
		Enseignant ens = enseignantDAO.findByEmail(email);
		if (ens == null) {
			throw new IllegalArgumentException("Enseignant introuvable");
		}
		switch (pfe.getStatut()) {
		case VALIDE:
			break;
		case DEPOSE:
			throw new IllegalStateException("Ce sujet n'est pas encore validé");
		default:
			throw new IllegalStateException("Ce sujet a déjà un encadrant");
		}
		if (pfe.getEncadrant() != null) {
			throw new IllegalStateException("Ce sujet a déjà un encadrant");
		}
		if (ens.getPfes().size() >= ens.getMaxPfe()) {
			throw new IllegalStateException("Quota maximum atteint (" + ens.getMaxPfe() + " PFE)");
		}
		pfe.setEncadrant(ens);
		pfe.setStatut(StatutPfe.ENCADRE);
		pfe.setDateLimiteDesistement(LocalDate.now().plusDays(7));
		ens.getPfes().add(pfe);
		pfeDAO.save(pfe);
	}

	@Override
	@Transactional
	public void seDesister(long idPfe, String email) {
		Pfe pfe = pfeDAO.findById(idPfe).orElseThrow(() -> new IllegalArgumentException("PFE introuvable"));
		switch (pfe.getStatut()) {
		case ENCADRE:
			break;
		default:
			throw new IllegalStateException("Désistement impossible depuis le statut " + pfe.getStatut());
		}
		Enseignant ens = pfe.getEncadrant();
		if (ens == null || !ens.getEmail().equals(email)) {
			throw new IllegalStateException("Vous n'encadrez pas ce sujet");
		}
		if (pfe.getDateLimiteDesistement() != null && LocalDate.now().isAfter(pfe.getDateLimiteDesistement())) {
			throw new IllegalStateException("La date limite de désistement est dépassée");
		}
		ens.getPfes().remove(pfe);
		pfe.setEncadrant(null);
		pfe.setStatut(StatutPfe.VALIDE);
		pfe.setDateLimiteDesistement(null);
		pfeDAO.save(pfe);
	}
	
	@Override
	@Transactional
	public List<PfeListItem> getPfesEncadres(String email) {
		Enseignant ens = enseignantDAO.findByEmail(email);
		if (ens == null) {
			throw new IllegalArgumentException("Enseignant introuvable");
		}
		List<PfeListItem> liste = new ArrayList<>();
		for (Pfe p : ens.getPfes()) {
			liste.add(convertir(p));
		}
		return liste;
	}

	
}