package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouter(Reservation r);
    List<Reservation> toutes();
    List<Reservation> debutApres(LocalDate date);   // 14
    List<Reservation> finAvant(LocalDate date);     // 15
}
