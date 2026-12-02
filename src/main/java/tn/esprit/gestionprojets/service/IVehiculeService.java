package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Categorie;
import tn.esprit.gestionprojets.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouter(Vehicule v);
    List<Vehicule> tous();

    List<Vehicule> parMarque(String marque);                          // 1
    List<Vehicule> parCategorie(Categorie categorie);                 // 2
    List<Vehicule> disponibles();                                     // 3
    List<Vehicule> marqueContient(String texte);                      // 5
    List<Vehicule> modeleCommencePar(String prefixe);                 // 6
    List<Vehicule> tarifSuperieurA(double tarif);                     // 8
    List<Vehicule> tarifInferieurA(double tarif);                     // 9
    List<Vehicule> tarifSuperieurOuEgalA(double tarif);               // 10
    List<Vehicule> marqueEtDisponible(String marque);                 // 11
    List<Vehicule> suvOuBerline();                                    // 12
    List<Vehicule> marqueEtTarifInferieur(String marque, double t);   // 13
    List<Vehicule> disponiblesTriesTarifCroissant();                  // 17
    List<Vehicule> tousTriesTarifDecroissant();                       // 18
}
