package tn.esprit.gestionprojets.service;

import tn.esprit.gestionprojets.entities.Agence;

import java.util.List;

public interface IAgenceService {
    Agence ajouter(Agence a);
    List<Agence> toutes();
    List<Agence> parVille(String ville);              // 4
    List<Agence> nomSeTerminePar(String suffixe);     // 7
}
