package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Agence;
import tn.esprit.gestionprojets.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService service;

    @PostMapping
    public Agence ajouter(@RequestBody Agence a) { return service.ajouter(a); }

    @GetMapping
    public List<Agence> toutes() { return service.toutes(); }

    // 4
    @GetMapping("/ville/{ville}")
    public List<Agence> parVille(@PathVariable String ville) { return service.parVille(ville); }

    // 7
    @GetMapping("/nom-se-termine-par")
    public List<Agence> nomSeTerminePar(@RequestParam String texte) { return service.nomSeTerminePar(texte); }
}
