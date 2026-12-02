package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojets.entities.Equipement;
import tn.esprit.gestionprojets.repository.EquipementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final EquipementRepository repo;

    @Override public Equipement ajouter(Equipement e) { return repo.save(e); }
    @Override public List<Equipement> tous() { return repo.findAll(); }
}
