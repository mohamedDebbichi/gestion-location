package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojets.entities.Reservation;
import tn.esprit.gestionprojets.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository repo;

    @Override public Reservation ajouter(Reservation r) { return repo.save(r); }
    @Override public List<Reservation> toutes() { return repo.findAll(); }
    @Override public List<Reservation> debutApres(LocalDate d) { return repo.findByDateDebutAfter(d); }
    @Override public List<Reservation> finAvant(LocalDate d) { return repo.findByDateFinBefore(d); }
}
