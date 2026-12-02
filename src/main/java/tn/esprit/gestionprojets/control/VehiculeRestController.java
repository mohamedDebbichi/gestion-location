package tn.esprit.gestionprojets.control;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionprojets.entities.Categorie;
import tn.esprit.gestionprojets.entities.Vehicule;
import tn.esprit.gestionprojets.service.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService service;

    @PostMapping
    public Vehicule ajouter(@RequestBody Vehicule v) { return service.ajouter(v); }

    @GetMapping
    public List<Vehicule> tous() { return service.tous(); }

    // 1
    @GetMapping("/marque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) { return service.parMarque(marque); }

    // 2
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> parCategorie(@PathVariable Categorie categorie) { return service.parCategorie(categorie); }

    // 3
    @GetMapping("/disponibles")
    public List<Vehicule> disponibles() { return service.disponibles(); }

    // 5
    @GetMapping("/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String texte) { return service.marqueContient(texte); }

    // 6
    @GetMapping("/modele-commence-par")
    public List<Vehicule> modeleCommencePar(@RequestParam String texte) { return service.modeleCommencePar(texte); }

    // 8
    @GetMapping("/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam(defaultValue = "100") double valeur) { return service.tarifSuperieurA(valeur); }

    // 9
    @GetMapping("/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam(defaultValue = "50") double valeur) { return service.tarifInferieurA(valeur); }

    // 10
    @GetMapping("/tarif-superieur-egal")
    public List<Vehicule> tarifSuperieurEgal(@RequestParam(defaultValue = "80") double valeur) { return service.tarifSuperieurOuEgalA(valeur); }

    // 11
    @GetMapping("/marque-et-disponible")
    public List<Vehicule> marqueEtDisponible(@RequestParam String marque) { return service.marqueEtDisponible(marque); }

    // 12
    @GetMapping("/suv-ou-berline")
    public List<Vehicule> suvOuBerline() { return service.suvOuBerline(); }

    // 13
    @GetMapping("/marque-et-tarif-inferieur")
    public List<Vehicule> marqueEtTarifInferieur(@RequestParam String marque,
                                                 @RequestParam(defaultValue = "100") double valeur) {
        return service.marqueEtTarifInferieur(marque, valeur);
    }

    // 17
    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<Vehicule> disponiblesTries() { return service.disponiblesTriesTarifCroissant(); }

    // 18
    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> triDecroissant() { return service.tousTriesTarifDecroissant(); }
}
