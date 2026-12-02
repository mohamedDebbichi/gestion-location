package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouter(Maintenance m);
    List<Maintenance> toutes();
    List<Maintenance> finEntre(LocalDate debut, LocalDate fin);   // 16
}
