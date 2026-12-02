package tn.esprit.gestionprojets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionprojets.entities.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByVille(String ville);              // 4
    List<Agence> findByNomEndingWith(String suffixe);    // 7
}
