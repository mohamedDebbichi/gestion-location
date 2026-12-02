package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement ajouter(Equipement e);
    List<Equipement> tous();
}
