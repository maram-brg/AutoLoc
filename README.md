# AutoLoc — autoloc-api

Projet Spring Boot développé dans le cadre de l'UP **ASI — Architecture des Systèmes d'Information** (ESPRIT, 26-27).

Application de gestion de location de véhicules : agences, employés, véhicules, clients, réservations, contrats, paiements, maintenance et équipements.

## Stack technique

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL (driver `mysql-connector-j`)
- Lombok
- Spring Boot Validation
- Spring Boot DevTools
- Maven

## Structure du projet

```
tn.esprit.autoloc
├── domain          # entités JPA et énumérations
├── repository      # interfaces Spring Data JPA
├── service         # couche métier
├── web.controller  # contrôleurs REST
└── web.dto         # DTOs
```

## Modèle de domaine

| Entité | Description |
|---|---|
| `Agence` | Agence de location (nom, ville, adresse, téléphone) |
| `Employe` | Employé rattaché à une agence (rôle : AGENT / MANAGER) |
| `Vehicule` | Véhicule proposé à la location (catégorie, statut, tarif journalier) |
| `Client` | Client de l'agence |
| `Reservation` | Réservation d'un véhicule par un client |
| `Contrat` | Contrat de location lié à une réservation |
| `Paiement` | Paiement associé à un contrat |
| `Maintenance` | Historique de maintenance d'un véhicule |
| `Equipement` | Équipement associé à un véhicule |

### Énumérations

- `RoleEmploye` : `AGENT`, `MANAGER`
- `CategorieVehicule` : `CITADINE`, `BERLINE`, `SUV`, `UTILITAIRE`
- `StatutVehicule` : `DISPONIBLE`, `LOUE`, `MAINTENANCE`
- `StatutReservation` : `EN_ATTENTE`, `CONFIRMEE`, `ANNULEE`, `TERMINEE`
- `ModePaiement` : `CARTE`, `ESPECES`, `VIREMENT`

## Prérequis

- JDK 17+
- Maven
- MySQL (installé et démarré)
- IntelliJ IDEA (Community ou Ultimate)

## Configuration

Renseigner `src/main/resources/application.properties` :

```properties
spring.application.name=autoloc-api

# Connexion à la base de données
spring.datasource.url=jdbc:mysql://localhost:3306/autoloc_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

# Hibernate / JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Logs
logging.level.org.hibernate.SQL=DEBUG
logging.level.tn.esprit.autoloc=INFO
```

> Le mot de passe est lu depuis la variable d'environnement `DB_PASSWORD` — à définir dans la configuration de lancement d'IntelliJ ou dans l'environnement système, pour éviter de committer un mot de passe en clair.

## Lancer le projet

```bash
mvn clean install
mvn spring-boot:run
```

Ou directement depuis IntelliJ : clic droit sur `AutolocApiApplication.java` → **Run**.

Au démarrage, Hibernate crée/actualise automatiquement le schéma dans la base `autoloc_db` (`ddl-auto=update`).

## Avancement

- [x] Atelier 1 — Initialisation du projet Spring Boot + entité `Vehicule`
- [x] Entités restantes (`Agence`, `Client`, `Employe`, `Equipement`, `Reservation`, `Contrat`, `Paiement`, `Maintenance`) sans associations
- [ ] Atelier 2 — Associations, cascade et stratégies de fetch
- [ ] Couche repository
- [ ] Couche service
- [ ] Contrôleurs REST
- [ ] DTOs

## Auteur

Maram Bourguiba — ESPRIT School of Engineering, filière CCE8