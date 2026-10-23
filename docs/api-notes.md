# Atelier 5 — API REST AutoLoc

## A. Endpoints

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| `AgenceController` | `GET /api/agences` | `IAgence.retrieveAgences()` | 200 | — |
| `AgenceController` | `GET /api/agences/{id}` | `IAgence.retrieveById(id)` | 200 | 404 |
| `AgenceController` | `POST /api/agences` | `IAgence.addAgence(agence)` | 201 | 400 |
| `AgenceController` | `PUT /api/agences/{id}` | `IAgence.updateAgence(agence)` | 200 | 404, 400 |
| `AgenceController` | `DELETE /api/agences/{id}` | `IAgence.deleteAgence(id)` | 204 | 404 |
| `ClientController` | `GET /api/clients` | `IClient.retrieveClients()` | 200 | — |
| `ClientController` | `GET /api/clients/{id}` | `IClient.retrieveById(id)` | 200 | 404 |
| `ClientController` | `POST /api/clients` | `IClient.addClient(client)` | 201 | 400 |
| `ClientController` | `PUT /api/clients/{id}` | `IClient.updateClient(client)` | 200 | 404, 400 |
| `ClientController` | `DELETE /api/clients/{id}` | `IClient.deleteClient(id)` | 204 | 404 |
| `ContratController` | `GET /api/contrats` | `IContrat.retrieveContrats()` | 200 | — |
| `ContratController` | `GET /api/contrats/{id}` | `IContrat.retrieveById(id)` | 200 | 404 |
| `ContratController` | `POST /api/contrats` | `IContrat.addContrat(contrat)` | 201 | 400 |
| `ContratController` | `PUT /api/contrats/{id}` | `IContrat.updateContrat(contrat)` | 200 | 404, 400 |
| `ContratController` | `DELETE /api/contrats/{id}` | `IContrat.deleteContrat(id)` | 204 | 404 |
| `EmployeController` | `GET /api/employes` | `IEmploye.retrieveEmployes()` | 200 | — |
| `EmployeController` | `GET /api/employes/{id}` | `IEmploye.retrieveById(id)` | 200 | 404 |
| `EmployeController` | `POST /api/employes` | `IEmploye.addEmploye(employe)` | 201 | 400 |
| `EmployeController` | `PUT /api/employes/{id}` | `IEmploye.updateEmploye(employe)` | 200 | 404, 400 |
| `EmployeController` | `DELETE /api/employes/{id}` | `IEmploye.deleteEmploye(id)` | 204 | 404 |
| `VehiculeController` | `GET /api/vehicules` | `IVehicule.retrieveAllVehicules()` | 200 | — |
| `VehiculeController` | `GET /api/vehicules/{id}` | `IVehicule.retrieveById(id)` | 200 | 404 |
| `VehiculeController` | `POST /api/vehicules` | `IVehicule.addVehicule(vehicule)` | 201 | 400 |
| `VehiculeController` | `PUT /api/vehicules/{id}` | `IVehicule.updateVehicule(vehicule)` | 200 | 404, 400 |
| `VehiculeController` | `DELETE /api/vehicules/{id}` | `IVehicule.deleteVehicule(id)` | 204 | 404 |
| `EquipementController` | `GET /api/equipements` | `IEquipement.retrieveAllEquipements()` | 200 | — |
| `EquipementController` | `GET /api/equipements/{id}` | `IEquipement.retrieveEquipement(id)` | 200 | 404 |
| `EquipementController` | `POST /api/equipements` | `IEquipement.addEquipement(equipement)` | 201 | 400 |
| `EquipementController` | `PUT /api/equipements/{id}` | `IEquipement.updateEquipement(equipement)` | 200 | 404, 400 |
| `EquipementController` | `DELETE /api/equipements/{id}` | `IEquipement.deleteEquipement(id)` | 204 | 404 |
| `ReservationController` | `GET /api/reservations` | `IReservation.retrieveAllReservations()` | 200 | — |
| `ReservationController` | `GET /api/reservations/{id}` | `IReservation.retrieveById(id)` | 200 | 404 |
| `ReservationController` | `POST /api/reservations` | `IReservation.addReservation(reservation)` | 201 | 400 |
| `ReservationController` | `PUT /api/reservations/{id}` | `IReservation.updateReservation(reservation)` | 200 | 404, 400 |
| `ReservationController` | `DELETE /api/reservations/{id}` | `IReservation.deleteReservation(id)` | 204 | 404 |
| `MaintenanceController` | `GET /api/maintenances` | `IMaintenance.getAllMaintenance()` | 200 | — |
| `MaintenanceController` | `GET /api/maintenances/{id}` | `IMaintenance.getMaintenanceById(id)` | 200 | 404 |
| `MaintenanceController` | `POST /api/maintenances` | `IMaintenance.addMaintenance(maintenance)` | 201 | 400 |
| `MaintenanceController` | `PUT /api/maintenances/{id}` | `IMaintenance.updateMaintenance(maintenance)` | 200 | 404, 400 |
| `MaintenanceController` | `DELETE /api/maintenances/{id}` | `IMaintenance.deleteMaintenance(id)` | 204 | 404 |
| `PaiementController` | `GET /api/paiements` | `IPaiement.retrieveAllPaiements()` | 200 | — |
| `PaiementController` | `GET /api/paiements/{id}` | `IPaiement.retrievePaiement(id)` | 200 | 404 |

Le préfixe `/api` est défini une seule fois dans `application.properties` avec `server.servlet.context-path=/api`. Un `POST /api/paiements` n'ayant aucune méthode associée renvoie 405 Method Not Allowed.

## B. Annotations Jackson

| Association | Annotation retenue | Justification |
|---|---|---|
| `Contrat.paiements` / `Paiement.contrat` | `@JsonManagedReference("contrat-paiements")` / `@JsonBackReference("contrat-paiements")` | Composition : les paiements sont créés dans le JSON du contrat (cascade `ALL`). La référence managée est sérialisée, la référence inverse est omise pour couper la boucle. |
| `Agence.employes`, `Agence.vehicules` | `@JsonIgnore` sur les collections | Les enfants (`Employe`, `Vehicule`) sont créés seuls et désignent leur agence par `{ "agence": { "id": ... } }`. La collection inverse n'a pas à être sérialisée. |
| `Client.reservations` | `@JsonIgnore` | Une réservation référence son client par identifiant ; la collection inverse provoquerait une boucle. |
| `Vehicule.maintenances`, `Vehicule.reservations` | `@JsonIgnore` | Les enfants référencent le véhicule ; la collection inverse est ignorée à la sérialisation. |
| `Equipement.vehicules` | `@JsonIgnore` | Côté inverse de la relation `ManyToMany` ; `Vehicule.equipements` reste le côté propriétaire. |
| `Contrat.reservation` | `@JsonIgnore` | Côté inverse de la relation `OneToOne` ; `Reservation.contrat` reste le côté propriétaire. |

`@JsonBackReference` n'est pas utilisé sur `Reservation.client` : la propriété serait ignorée aussi à la lecture, et le POST créerait une réservation sans client. `@JsonIgnore` supprime la propriété des deux sens, tandis que `@JsonBackReference` ne la supprime qu'à la sérialisation et permet de reconstruire le lien à la désérialisation.

## C. Postman et Swagger

Postman sert à tester et rejouer les requêtes. Exemple concret : `POST {{baseUrl}}/api/contrats` avec un corps JSON, puis un script `After response` qui vérifie `pm.response.to.have.status(201)` et mémorise `pm.response.json().idContrat` dans la variable d'environnement `contratId` pour les requêtes suivantes (consultation, modification, suppression). Le cas `GET /api/contrats/9999` vérifie le 404 et `POST` avec un `idContrat` vérifie le 400.

Swagger UI sert à documenter et explorer l'API : la spécification OpenAPI est générée au démarrage par SpringDoc à partir des contrôleurs. Exemple concret : dans Swagger UI, le groupe « Contrats » expose `GET /api/contrats/{id}` avec le résumé « Consulter un contrat », les réponses 200 et 404, et le bouton *Try it out* permet d'exécuter la requête. Postman et Swagger sont complémentaires : Postman pour les scénarios et assertions, Swagger pour le contrat synchronisé avec le code.

## D. Anomalies SonarQube

| Règle | Explication | Correction |
|---|---|---|
| `java:S1128` — imports inutiles | Les implémentations de services contenaient des imports non utilisés (`HashSet`, `Set`, `Collectors`, `Paiement`, `Vehicule`, `IPaiementRepo`...). | Imports supprimés dans les classes concernées ; la compilation reste verte. |
| `java:S1068` — champ privé non utilisé | `AgenceServiceImpl` injectait `IEmployeRepo employeeRepo` sans l'utiliser ; `ReservationServiceImpl` injectait `IPaiementRepo paiementRepo` sans l'utiliser. | Champs et imports associés supprimés ; l'injection par constructeur reste limitée aux dépendances réellement utilisées. |
| `java:S4684` — exposition d'entités JPA | Les contrôleurs retournent directement les entités, ce qui couple l'API au modèle et expose les champs internes. | Anomalie volontairement conservée à l'atelier 5 ; elle sera corrigée au chapitre 10 par des DTO. |

## E. Questions de compréhension

1. **Quel composant reçoit toutes les requêtes, et comment retrouve-t-il la méthode du contrôleur à appeler ?**
   `DispatcherServlet` reçoit toutes les requêtes HTTP. Il consulte les `HandlerMapping` pour trouver le contrôleur et la méthode correspondant au verbe et à l'URL, puis invoque la méthode via un `HandlerAdapter`.

2. **Pourquoi `ContratController` dépend-il de `IContratService` et non de `ContratRepository` ni de `ContratServiceImpl` ?**
   Parce que le contrôleur ne doit dépendre que du contrat métier (l'interface du service). Il reste découplé de l'implémentation et de la persistance, ce qui facilite les tests, le remplacement de l'implémentation et le respect de l'architecture en couches.

3. **Pourquoi un POST renvoie-t-il 201 et un DELETE 204 ? Pourquoi une ressource absente donne-t-elle 404 et non 500 ?**
   Le POST crée une ressource : 201 Created avec l'identifiant généré. Le DELETE réussit sans contenu à retourner : 204 No Content. Une ressource absente est une erreur du client (URL valide, identifiant inconnu) : `ResourceNotFoundException` est traduite en 404 par `GlobalExceptionHandler`. Un 500 signalerait une erreur interne du serveur.

4. **Pourquoi `PaiementController` n'expose-t-il que des GET ? Quelle réponse reçoit un POST `/api/paiements` ?**
   Les paiements sont gérés par la cascade `Contrat → Paiement` : `PaiementService` est en lecture seule et les paiements sont créés avec leur contrat. Un `POST /api/paiements` n'a pas de mapping : Spring MVC renvoie **405 Method Not Allowed**.

5. **Quels risques présente l'exposition directe des entités JPA ? Pourquoi `Contrat.paiements` utilise-t-il `@JsonManagedReference` alors que `Agence.vehicules` utilise `@JsonIgnore` ?**
   Exposer les entités expose des champs internes, couple l'API au schéma de la base et peut provoquer des boucles de sérialisation ou le chargement d'associations non désirées. `Contrat.paiements` est une composition créée dans le JSON du contrat : `@JsonManagedReference` sérialise la collection et `@JsonBackReference` coupe la boucle tout en permettant la désérialisation. `Agence.vehicules` est une collection inverse : les véhicules sont créés seuls avec `{ "agence": { "id": ... } }`, donc la collection n'a pas besoin d'être exposée et `@JsonIgnore` évite la boucle.
