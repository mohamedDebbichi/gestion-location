package tn.esprit.gestionprojets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionprojets.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByDateDebutAfter(LocalDate date);   // 14
    List<Reservation> findByDateFinBefore(LocalDate date);    // 15
}
