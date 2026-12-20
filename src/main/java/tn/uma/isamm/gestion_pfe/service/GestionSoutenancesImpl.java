package tn.uma.isamm.gestion_pfe.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.AccessDeniedException;
import tn.uma.isamm.gestion_pfe.dao.UtilisateurDAO;
import tn.uma.isamm.gestion_pfe.dto.ResultatDetail;
import tn.uma.isamm.gestion_pfe.entities.Etudiant;
import tn.uma.isamm.gestion_pfe.entities.Utilisateur;
import tn.uma.isamm.gestion_pfe.dto.ResultatForm;
import tn.uma.isamm.gestion_pfe.dao.EnseignantDAO;
import tn.uma.isamm.gestion_pfe.dao.PfeDAO;
import tn.uma.isamm.gestion_pfe.dao.SoutenanceDAO;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceForm;
import tn.uma.isamm.gestion_pfe.dto.SoutenanceListItem;
import tn.uma.isamm.gestion_pfe.entities.Enseignant;
import tn.uma.isamm.gestion_pfe.entities.Pfe;
import tn.uma.isamm.gestion_pfe.entities.Soutenance;
import tn.uma.isamm.gestion_pfe.entities.StatutPfe;
import tn.uma.isamm.gestion_pfe.entities.Role;

@Service
public class GestionSoutenancesImpl implements GestionSoutenances {

	private final SoutenanceDAO soutenanceDAO;
	private final PfeDAO pfeDAO;
	private final EnseignantDAO enseignantDAO;
	private final UtilisateurDAO utilisateurDAO;

	public GestionSoutenancesImpl(SoutenanceDAO soutenanceDAO, PfeDAO pfeDAO, EnseignantDAO enseignantDAO,
			UtilisateurDAO utilisateurDAO) {
		super();
		this.soutenanceDAO = soutenanceDAO;
		this.pfeDAO = pfeDAO;
		this.enseignantDAO = enseignantDAO;
		this.utilisateurDAO = utilisateurDAO;
	}

	@Override
	@Transactional
	public List<SoutenanceListItem> getAllSoutenances() {
		List<Soutenance> soutenances = soutenanceDAO.findAll();
		List<SoutenanceListItem> liste = new ArrayList<>();
		for (Soutenance s : soutenances) {
			liste.add(convertir(s));
		}
		return liste;
	}

	@Override
	@Transactional
	public void planifier(SoutenanceForm form) {
		Pfe pfe = pfeDAO.findById(form.getIdPfe()).orElseThrow(() -> new IllegalArgumentException("PFE introuvable"));
		switch (pfe.getStatut()) {
			case ENCADRE:
				break;
			case SOUTENANCE_PLANIFIEE:
				throw new IllegalStateException("Une soutenance est déjà planifiée pour ce PFE");
			default:
				throw new IllegalStateException("Le PFE doit être encadré avant la planification");
		}
		if (form.getDateSoutenance().isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("La date de soutenance ne peut pas être dans le passé");
		}
		Enseignant encadrant = pfe.getEncadrant();
		Enseignant rapporteur = trouverEnseignant(form.getIdRapporteur());
		Enseignant president = trouverEnseignant(form.getIdPresident());
		Enseignant membre = null;
		if (form.getIdMembre() != null) {
			membre = trouverEnseignant(form.getIdMembre());
		}
		long idEncadrant = encadrant.getIdUtilisateur();
		long idRapporteur = rapporteur.getIdUtilisateur();
		long idPresident = president.getIdUtilisateur();
		if (idRapporteur == idEncadrant || idPresident == idEncadrant || idRapporteur == idPresident) {
			throw new IllegalStateException("Un même enseignant ne peut pas occuper deux rôles dans le jury");
		}
		if (membre != null) {
			long idMembre = membre.getIdUtilisateur();
			if (idMembre == idEncadrant || idMembre == idRapporteur || idMembre == idPresident) {
				throw new IllegalStateException("Un même enseignant ne peut pas occuper deux rôles dans le jury");
			}
		}
		LocalDate jour = form.getDateSoutenance();
		LocalTime heure = form.getHeure();
		if (soutenanceDAO.existsByDateSoutenanceAndHeureAndSalle(jour, heure, form.getSalle())) {
			throw new IllegalStateException("Cette salle est déjà réservée à ce créneau");
		}
		verifierDisponibilite(encadrant, jour, heure);
		verifierDisponibilite(rapporteur, jour, heure);
		verifierDisponibilite(president, jour, heure);
		if (membre != null) {
			verifierDisponibilite(membre, jour, heure);
		}
		Soutenance s = new Soutenance(jour, heure, form.getSalle(), pfe, encadrant, rapporteur, president, membre);
		soutenanceDAO.save(s);
		pfe.setStatut(StatutPfe.SOUTENANCE_PLANIFIEE);
		pfeDAO.save(pfe);
	}

	private Enseignant trouverEnseignant(Long id) {
		return enseignantDAO.findById(id).orElseThrow(() -> new IllegalArgumentException("Enseignant introuvable"));
	}

	private void verifierDisponibilite(Enseignant e, LocalDate jour, LocalTime heure) {
		if (soutenanceDAO.countConflitsEnseignant(e.getIdUtilisateur(), jour, heure) > 0) {
			throw new IllegalStateException(nomComplet(e) + " fait déjà partie d'un jury à ce créneau");
		}
	}

	private String nomComplet(Enseignant e) {
		return e.getNom() + " " + e.getPrenom();
	}

	@Override
	@Transactional
	public List<SoutenanceListItem> getSoutenancesParStatutPfe(StatutPfe statut) {
		List<Soutenance> soutenances = soutenanceDAO.findByPfeStatut(statut);
		List<SoutenanceListItem> liste = new ArrayList<>();
		for (Soutenance s : soutenances) {
			liste.add(convertir(s));
		}
		return liste;
	}

	@Override
	@Transactional
	public SoutenanceListItem getSoutenance(long idSoutenance) {
		Soutenance s = soutenanceDAO.findById(idSoutenance)
				.orElseThrow(() -> new IllegalArgumentException("Soutenance introuvable"));
		return convertir(s);
	}

	@Override
	@Transactional
	public void saisirResultat(ResultatForm form) {
		Soutenance s = soutenanceDAO.findById(form.getIdSoutenance())
				.orElseThrow(() -> new IllegalArgumentException("Soutenance introuvable"));
		Pfe pfe = s.getPfe();
		switch (pfe.getStatut()) {
			case SOUTENANCE_PLANIFIEE:
				break;
			case SOUTENU:
				throw new IllegalStateException("Le résultat de ce PFE est déjà enregistré");
			default:
				throw new IllegalStateException("Transition impossible depuis le statut " + pfe.getStatut());
		}
		s.setNote(form.getNote());
		s.setMention(form.getMention());
		s.setRemarques(form.getRemarques());
		soutenanceDAO.save(s);
		pfe.setStatut(StatutPfe.SOUTENU);
		pfeDAO.save(pfe);
	}

	@Override
	@Transactional
	public List<SoutenanceListItem> getSoutenancesDuJour(LocalDate jour) {
		List<SoutenanceListItem> liste = new ArrayList<>();
		for (Soutenance s : soutenanceDAO.findByDateSoutenanceOrderByHeure(jour)) {
			liste.add(convertir(s));
		}
		return liste;
	}

	private SoutenanceListItem convertir(Soutenance s) {
		String membre = "";
		if (s.getMembre() != null) {
			membre = nomComplet(s.getMembre());
		}
		return new SoutenanceListItem(s.getIdSoutenance(), s.getPfe().getTitre(), s.getDateSoutenance(),
				s.getHeure(), s.getSalle(), nomComplet(s.getEncadrant()), nomComplet(s.getRapporteur()),
				nomComplet(s.getPresident()), membre);
	}

	@Override
	@Transactional
	public ResultatDetail consulterResultat(long idPfe, String email) {
		Utilisateur u = utilisateurDAO.findByEmail(email);
		if (u == null) {
			throw new AccessDeniedException("Utilisateur inconnu");
		}
		Soutenance s = soutenanceDAO.findByPfeIdPfe(idPfe);
		if (s == null) {
			if (u.getRole() == Role.ADMINISTRATEUR) {
				throw new IllegalArgumentException("Aucune soutenance pour ce PFE");
			}
			throw new AccessDeniedException("Accès refusé aux résultats de ce PFE");
		}
		Pfe pfe = s.getPfe();
		boolean autorise = false;
		switch (u.getRole()) {
			case ADMINISTRATEUR:
				autorise = true;
				break;
			case ENSEIGNANT:
				autorise = estDansJury(s, email);
				break;
			case ETUDIANT:
				autorise = estEtudiantDuPfe(pfe, email);
				break;
		}
		if (!autorise) {
			throw new AccessDeniedException("Accès refusé aux résultats de ce PFE");
		}
		if (pfe.getStatut() != StatutPfe.SOUTENU) {
			throw new IllegalStateException("Le résultat n'est pas encore publié");
		}
		String etudiants = "";
		for (Etudiant e : pfe.getEtudiants()) {
			etudiants = etudiants + e.getNom() + " " + e.getPrenom() + " ; ";
		}
		return new ResultatDetail(pfe.getTitre(), etudiants, s.getDateSoutenance(), s.getNote(), s.getMention(),
				s.getRemarques());
	}

	private boolean estDansJury(Soutenance s, String email) {
		if (s.getEncadrant().getEmail().equals(email)) {
			return true;
		}
		if (s.getRapporteur().getEmail().equals(email)) {
			return true;
		}
		if (s.getPresident().getEmail().equals(email)) {
			return true;
		}
		return s.getMembre() != null && s.getMembre().getEmail().equals(email);
	}

	private boolean estEtudiantDuPfe(Pfe pfe, String email) {
		for (Etudiant e : pfe.getEtudiants()) {
			if (e.getEmail().equals(email)) {
				return true;
			}
		}
		return false;
	}

}