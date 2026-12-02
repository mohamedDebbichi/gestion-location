package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Equipement;
import tn.esprit.gestionprojets.service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementRestController {

    private final IEquipementService service;

    @PostMapping
    public Equipement ajouter(@RequestBody Equipement e) { return service.ajouter(e); }

    @GetMapping
    public List<Equipement> tous() { return service.tous(); }
}
