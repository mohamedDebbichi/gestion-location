package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.gestionprojets.entities.Agence;
import tn.esprit.gestionprojets.entities.Employe;
import tn.esprit.gestionprojets.entities.Equipement;
import tn.esprit.gestionprojets.entities.Vehicule;
import tn.esprit.gestionprojets.repository.AgenceRepository;
import tn.esprit.gestionprojets.repository.EmployeRepository;
import tn.esprit.gestionprojets.repository.EquipementRepository;
import tn.esprit.gestionprojets.repository.VehiculeRepository;

@Service
@RequiredArgsConstructor
public class AffectationServiceImpl implements IAffectationService {

    private final EmployeRepository employeRepo;
    private final AgenceRepository agenceRepo;
    private final VehiculeRepository vehiculeRepo;
    private final EquipementRepository equipementRepo;

    // ------------------------------------------------------------------
    // @ManyToOne - Scenario 1
    // ------------------------------------------------------------------

    /** Retire l'employe de son agence actuelle (agence = null). */
    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepo.findById(idEmploye)
                .orElseThrow(() -> introuvable("Employe", idEmploye));

        employe.setAgence(null);
        return employeRepo.save(employe);
    }

    /**
     * Affecte l'employe a une agence.
     * Un employe ne peut appartenir qu'a une seule agence a la fois :
     * s'il est deja affecte, il faut d'abord le desaffecter.
     */
    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepo.findById(idEmploye)
                .orElseThrow(() -> introuvable("Employe", idEmploye));
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> introuvable("Agence", idAgence));

        if (employe.getAgence() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "L'employe " + idEmploye + " est deja affecte a l'agence "
                            + employe.getAgence().getId() + " : desaffectez-le d'abord.");
        }

        employe.setAgence(agence);
        return employeRepo.save(employe);
    }

    // ------------------------------------------------------------------
    // @ManyToOne - Scenario 2
    // ------------------------------------------------------------------

    /** Rattache un vehicule (neuf) a une agence. */
    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> introuvable("Vehicule", idVehicule));
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> introuvable("Agence", idAgence));

        vehicule.setAgence(agence);
        return vehiculeRepo.save(vehicule);
    }

    // ------------------------------------------------------------------
    // @ManyToMany - Scenario 3
    // ------------------------------------------------------------------

    /** Installe un equipement (ex : siege bebe) sur un vehicule. */
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> introuvable("Vehicule", idVehicule));
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> introuvable("Equipement", idEquipement));

        // Set => pas de doublon si l'equipement est deja installe
        vehicule.getEquipements().add(equipement);
        return vehiculeRepo.save(vehicule);
    }

    /** Retire un equipement d'un vehicule (au retour du vehicule). */
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> introuvable("Vehicule", idVehicule));
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> introuvable("Equipement", idEquipement));

        boolean retire = vehicule.getEquipements().removeIf(eq -> eq.getId().equals(equipement.getId()));
        if (!retire) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "L'equipement " + idEquipement + " n'est pas installe sur le vehicule " + idVehicule);
        }
        return vehiculeRepo.save(vehicule);
    }

    private ResponseStatusException introuvable(String entite, Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, entite + " introuvable : id = " + id);
    }
}
