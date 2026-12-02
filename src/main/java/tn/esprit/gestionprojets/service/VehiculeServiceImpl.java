package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojets.entities.Categorie;
import tn.esprit.gestionprojets.entities.Statut;
import tn.esprit.gestionprojets.entities.Vehicule;
import tn.esprit.gestionprojets.repository.VehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository repo;

    @Override public Vehicule ajouter(Vehicule v) { return repo.save(v); }
    @Override public List<Vehicule> tous() { return repo.findAll(); }

    @Override public List<Vehicule> parMarque(String marque) { return repo.findByMarque(marque); }
    @Override public List<Vehicule> parCategorie(Categorie c) { return repo.findByCategorie(c); }
    @Override public List<Vehicule> disponibles() { return repo.findByStatut(Statut.DISPONIBLE); }
    @Override public List<Vehicule> marqueContient(String t) { return repo.findByMarqueContaining(t); }
    @Override public List<Vehicule> modeleCommencePar(String p) { return repo.findByModeleStartingWith(p); }
    @Override public List<Vehicule> tarifSuperieurA(double t) { return repo.findByTarifJournalierGreaterThan(t); }
    @Override public List<Vehicule> tarifInferieurA(double t) { return repo.findByTarifJournalierLessThan(t); }
    @Override public List<Vehicule> tarifSuperieurOuEgalA(double t) { return repo.findByTarifJournalierGreaterThanEqual(t); }
    @Override public List<Vehicule> marqueEtDisponible(String m) { return repo.findByMarqueAndStatut(m, Statut.DISPONIBLE); }
    @Override public List<Vehicule> suvOuBerline() { return repo.findByCategorieOrCategorie(Categorie.SUV, Categorie.BERLINE); }
    @Override public List<Vehicule> marqueEtTarifInferieur(String m, double t) { return repo.findByMarqueAndTarifJournalierLessThan(m, t); }
    @Override public List<Vehicule> disponiblesTriesTarifCroissant() { return repo.findByStatutOrderByTarifJournalierAsc(Statut.DISPONIBLE); }
    @Override public List<Vehicule> tousTriesTarifDecroissant() { return repo.findAllByOrderByTarifJournalierDesc(); }
}
