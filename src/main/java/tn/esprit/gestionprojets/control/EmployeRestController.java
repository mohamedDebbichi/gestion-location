package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Employe;
import tn.esprit.gestionprojets.service.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmployeService service;

    @PostMapping
    public Employe ajouter(@RequestBody Employe e) { return service.ajouter(e); }

    @GetMapping
    public List<Employe> tous() { return service.tous(); }
}
