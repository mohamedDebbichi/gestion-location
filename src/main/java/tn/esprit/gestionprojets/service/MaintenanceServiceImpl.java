package tn.esprit.gestionprojets.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojets.entities.Maintenance;
import tn.esprit.gestionprojets.repository.MaintenanceRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final MaintenanceRepository repo;

    @Override public Maintenance ajouter(Maintenance m) { return repo.save(m); }
    @Override public List<Maintenance> toutes() { return repo.findAll(); }
    @Override public List<Maintenance> finEntre(LocalDate d, LocalDate f) { return repo.findByDateFinBetween(d, f); }
}
