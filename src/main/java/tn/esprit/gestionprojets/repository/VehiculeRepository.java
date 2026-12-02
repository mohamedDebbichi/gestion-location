package tn.esprit.gestionprojets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionprojets.entities.Categorie;
import tn.esprit.gestionprojets.entities.Statut;
import tn.esprit.gestionprojets.entities.Vehicule;

import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Partie I - Recherches simples
    List<Vehicule> findByMarque(String marque);                                   // 1
    List<Vehicule> findByCategorie(Categorie categorie);                          // 2
    List<Vehicule> findByStatut(Statut statut);                                   // 3

    // Partie II - Recherches partielles
    List<Vehicule> findByMarqueContaining(String texte);                          // 5
    List<Vehicule> findByModeleStartingWith(String prefixe);                      // 6

    // Partie III - Comparaisons numeriques
    List<Vehicule> findByTarifJournalierGreaterThan(double tarif);                // 8
    List<Vehicule> findByTarifJournalierLessThan(double tarif);                   // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(double tarif);           // 10

    // Partie IV - Combinaison de criteres
    List<Vehicule> findByMarqueAndStatut(String marque, Statut statut);          // 11
    List<Vehicule> findByCategorieOrCategorie(Categorie c1, Categorie c2);        // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, double tarif); // 13

    // Partie VI - Tri
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(Statut statut);          // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                         // 18
}
