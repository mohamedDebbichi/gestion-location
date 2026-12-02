# Atelier Keywords - Spring Data JPA (location de vehicules)

Lancer : `mvn spring-boot:run`
Swagger : http://localhost:8080/swagger-ui/index.html
Console H2 : http://localhost:8080/h2-console  (jdbc:h2:mem:locationdb, user sa, mot de passe vide)

## Scenarios -> endpoints
| N | Repository | Endpoint |
|---|------------|----------|
| 1 | VehiculeRepository.findByMarque | GET /api/vehicules/marque/{marque} |
| 2 | findByCategorie | GET /api/vehicules/categorie/{categorie} |
| 3 | findByStatut | GET /api/vehicules/disponibles |
| 4 | AgenceRepository.findByVille | GET /api/agences/ville/{ville} |
| 5 | findByMarqueContaining | GET /api/vehicules/marque-contient?texte= |
| 6 | findByModeleStartingWith | GET /api/vehicules/modele-commence-par?texte= |
| 7 | AgenceRepository.findByNomEndingWith | GET /api/agences/nom-se-termine-par?texte= |
| 8 | findByTarifJournalierGreaterThan | GET /api/vehicules/tarif-superieur?valeur=100 |
| 9 | findByTarifJournalierLessThan | GET /api/vehicules/tarif-inferieur?valeur=50 |
| 10 | findByTarifJournalierGreaterThanEqual | GET /api/vehicules/tarif-superieur-egal?valeur=80 |
| 11 | findByMarqueAndStatut | GET /api/vehicules/marque-et-disponible?marque= |
| 12 | findByCategorieOrCategorie | GET /api/vehicules/suv-ou-berline |
| 13 | findByMarqueAndTarifJournalierLessThan | GET /api/vehicules/marque-et-tarif-inferieur?marque=&valeur=100 |
| 14 | ReservationRepository.findByDateDebutAfter | GET /api/reservations/debut-apres?date=2026-11-25 |
| 15 | findByDateFinBefore | GET /api/reservations/fin-avant?date=2026-12-31 |
| 16 | MaintenanceRepository.findByDateFinBetween | GET /api/maintenances/fin-entre?debut=2026-11-01&fin=2026-11-30 |
| 17 | findByStatutOrderByTarifJournalierAsc | GET /api/vehicules/disponibles/tri-tarif-croissant |
| 18 | findAllByOrderByTarifJournalierDesc | GET /api/vehicules/tri-tarif-decroissant |

---

# Atelier Services : Affectation et desaffectations

Relations : `Employe` -> `Agence` (@ManyToOne), `Vehicule` -> `Agence` (@ManyToOne), `Vehicule` <-> `Equipement` (@ManyToMany).
Code des 5 methodes : `service/IAffectationService` et `service/AffectationServiceImpl`.

| Scenario | Methode | Endpoint |
|---|---|---|
| 1 | desaffecterEmploye(idEmploye) | PUT /api/affectations/employes/{idEmploye}/desaffecter |
| 1 | affecterEmploye(idEmploye, idAgence) | PUT /api/affectations/employes/{idEmploye}/agence/{idAgence} |
| 2 | affecterVehicule(idVehicule, idAgence) | PUT /api/affectations/vehicules/{idVehicule}/agence/{idAgence} |
| 3 | affecterEquipement(idVehicule, idEquipement) | PUT /api/affectations/vehicules/{idVehicule}/equipements/{idEquipement} |
| 3 | desaffecterEquipement(idVehicule, idEquipement) | DELETE /api/affectations/vehicules/{idVehicule}/equipements/{idEquipement} |

Donnees de test : employes 1 (Sfax), 2 (Tunis), 3 (sans agence) ; agences 1 (Tunis), 2 (Sfax), 3 (Sousse) ; equipements 1 (Siege bebe), 2 (GPS), 3 (Porte-bagages).
