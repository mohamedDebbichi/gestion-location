package tn.esprit.gestionprojets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionprojets.entities.Employe;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {
}
