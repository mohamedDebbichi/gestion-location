package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Employe;

import java.util.List;

public interface IEmployeService {
    Employe ajouter(Employe e);
    List<Employe> tous();
}
