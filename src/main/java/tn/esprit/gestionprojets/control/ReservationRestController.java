package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Reservation;
import tn.esprit.gestionprojets.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationService service;

    @PostMapping
    public Reservation ajouter(@RequestBody Reservation r) { return service.ajouter(r); }

    @GetMapping
    public List<Reservation> toutes() { return service.toutes(); }

    // 14
    @GetMapping("/debut-apres")
    public List<Reservation> debutApres(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.debutApres(date);
    }

    // 15
    @GetMapping("/fin-avant")
    public List<Reservation> finAvant(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.finAvant(date);
    }
}
