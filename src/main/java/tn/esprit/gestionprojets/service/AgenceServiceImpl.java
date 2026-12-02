package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojets.entities.Agence;
import tn.esprit.gestionprojets.repository.AgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository repo;

    @Override public Agence ajouter(Agence a) { return repo.save(a); }
    @Override public List<Agence> toutes() { return repo.findAll(); }
    @Override public List<Agence> parVille(String ville) { return repo.findByVille(ville); }
    @Override public List<Agence> nomSeTerminePar(String s) { return repo.findByNomEndingWith(s); }
}
