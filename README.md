# Gestion des PFE (ISAMM, 3INLOG, DWA 2026)

Application web Spring Boot, Spring Data JPA, Thymeleaf et Spring Security.

## Lancer

    .\mvnw spring-boot:run

Puis ouvrir http://localhost:8080 Prérequis : MySQL, par exemple avec Docker :
    docker run -d --name mysql-pfe -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=gestion_pfe -p 3306:3306 -v mysql-pfe-data:/var/lib/mysql mysql:8.4
Les données sont conservées dans MySQL.
Java 17 ou plus est nécessaire.

## Compte administrateur

- admin@isamm.tn / admin123 (créé au démarrage)
- L'admin crée les enseignants (avec leur quota) et les autres admins.
- Les étudiants s'inscrivent via /inscription.

## Rôles

- ETUDIANT : dépôt du sujet, confirmation du binôme, tableau de bord, résultat de son PFE
- ENSEIGNANT : choix des sujets, désistement, PFE encadrés, planning, recherche
- ADMINISTRATEUR : validation, soutenances, résultats, tableau de bord, statistiques, exports

## Règles métier

- Ingénieur : PFE seul. Licence : binôme à confirmer. Un étudiant = un seul PFE.
- Quota par enseignant, un seul encadrant par sujet, désistement possible 7 jours après le choix.
- Jury : encadrant, rapporteur, président (+ membre). Pas de conflit de salle ni d'enseignant au même créneau.
- Résultats : visibles seulement par l'admin, le jury et les étudiants du PFE.

## Scénario de test

1. Admin : créer un enseignant. 2. Étudiants : s'inscrire, déposer. 3. Admin : valider.
2. Enseignant : choisir. 5. Admin : planifier, saisir le résultat. 6. Consulter le résultat.
