package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojets.entities.Employe;
import tn.esprit.gestionprojets.repository.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository repo;

    @Override public Employe ajouter(Employe e) { return repo.save(e); }
    @Override public List<Employe> tous() { return repo.findAll(); }
}
