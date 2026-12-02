package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Employe;
import tn.esprit.gestionprojets.entities.Vehicule;
import tn.esprit.gestionprojets.service.IAffectationService;

@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
public class AffectationRestController {

    private final IAffectationService service;

    // ---- @ManyToOne : Employe -> Agence (scenario 1) ----
    @PutMapping("/employes/{idEmploye}/desaffecter")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return service.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/employes/{idEmploye}/agence/{idAgence}")
    public Employe affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return service.affecterEmploye(idEmploye, idAgence);
    }

    // ---- @ManyToOne : Vehicule -> Agence (scenario 2) ----
    @PutMapping("/vehicules/{idVehicule}/agence/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return service.affecterVehicule(idVehicule, idAgence);
    }

    // ---- @ManyToMany : Vehicule <-> Equipement (scenario 3) ----
    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return service.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return service.desaffecterEquipement(idVehicule, idEquipement);
    }
}
