package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Maintenance;
import tn.esprit.gestionprojets.service.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenanceService service;

    @PostMapping
    public Maintenance ajouter(@RequestBody Maintenance m) { return service.ajouter(m); }

    @GetMapping
    public List<Maintenance> toutes() { return service.toutes(); }

    // 16
    @GetMapping("/fin-entre")
    public List<Maintenance> finEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return service.finEntre(debut, fin);
    }
}
