package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Employe;
import tn.esprit.gestionprojets.entities.Vehicule;

public interface IAffectationService {

    // @ManyToOne - Scenario 1 : mutation d'un employe (desaffecter puis affecter)
    Employe desaffecterEmploye(Long idEmploye);
    Employe affecterEmploye(Long idEmploye, Long idAgence);

    // @ManyToOne - Scenario 2 : un vehicule neuf est rattache a une agence
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    // @ManyToMany - Scenario 3 : installer / retirer un equipement (siege bebe)
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
