package tn.esprit.gestionprojets.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tn.esprit.gestionprojets.entities.*;
import tn.esprit.gestionprojets.repository.*;

import java.time.LocalDate;

/** Insere des donnees de test au demarrage (18 scenarios Keywords + scenarios d'affectation). */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AgenceRepository agenceRepo;
    private final VehiculeRepository vehiculeRepo;
    private final ReservationRepository reservationRepo;
    private final MaintenanceRepository maintenanceRepo;
    private final EmployeRepository employeRepo;
    private final EquipementRepository equipementRepo;

    @Override
    public void run(String... args) {
        if (agenceRepo.count() > 0) return;

        Agence a1 = agenceRepo.save(new Agence(null, "Agence Tunis Centre", "Tunis", "Av. Habib Bourguiba"));
        Agence a2 = agenceRepo.save(new Agence(null, "Agence Sfax Premium", "Sfax", "Route de Tunis"));
        Agence a3 = agenceRepo.save(new Agence(null, "Agence Sousse Premium", "Sousse", "Port El Kantaoui"));

        Vehicule v1 = vehiculeRepo.save(new Vehicule(null, "Peugeot", "208", Categorie.CITADINE, Statut.DISPONIBLE, 45, a1));
        Vehicule v2 = vehiculeRepo.save(new Vehicule(null, "Peugeot", "3008", Categorie.SUV, Statut.DISPONIBLE, 120, a1));
        Vehicule v3 = vehiculeRepo.save(new Vehicule(null, "Renault", "Clio", Categorie.CITADINE, Statut.LOUE, 40, a2));
        Vehicule v4 = vehiculeRepo.save(new Vehicule(null, "Renault", "Megane", Categorie.BERLINE, Statut.DISPONIBLE, 80, a2));
        Vehicule v5 = vehiculeRepo.save(new Vehicule(null, "BMW", "X5", Categorie.SUV, Statut.EN_MAINTENANCE, 250, a3));
        Vehicule v6 = vehiculeRepo.save(new Vehicule(null, "Mercedes", "Classe C", Categorie.BERLINE, Statut.DISPONIBLE, 180, a3));
        vehiculeRepo.save(new Vehicule(null, "Kia", "Picanto", Categorie.CITADINE, Statut.DISPONIBLE, 35, a1));
        vehiculeRepo.save(new Vehicule(null, "Renault", "Kangoo", Categorie.UTILITAIRE, Statut.DISPONIBLE, 70, a2));

        reservationRepo.save(new Reservation(null, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), "Ali Ben Salah", v1));
        reservationRepo.save(new Reservation(null, LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 15), "Sana Trabelsi", v3));
        reservationRepo.save(new Reservation(null, LocalDate.of(2027, 1, 5), LocalDate.of(2027, 1, 12), "Omar Gharbi", v6));

        maintenanceRepo.save(new Maintenance(null, "Vidange", LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 3), v5));
        maintenanceRepo.save(new Maintenance(null, "Freins", LocalDate.of(2026, 11, 10), LocalDate.of(2026, 11, 20), v2));
        maintenanceRepo.save(new Maintenance(null, "Pneus", LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 12), v4));

        // --- Donnees pour les scenarios d'affectation / desaffectation ---
        employeRepo.save(new Employe(null, "Ben Ali", "Sami", "Agent de location", a2));   // en poste a Sfax
        employeRepo.save(new Employe(null, "Trabelsi", "Leila", "Responsable", a1));       // en poste a Tunis
        employeRepo.save(new Employe(null, "Gharbi", "Karim", "Agent de location", null)); // sans agence

        equipementRepo.save(new Equipement(null, "Siege bebe", "Siege auto groupe 0+/1"));
        equipementRepo.save(new Equipement(null, "GPS", "Navigation embarquee"));
        equipementRepo.save(new Equipement(null, "Porte-bagages", "Barres de toit"));
    }
}
