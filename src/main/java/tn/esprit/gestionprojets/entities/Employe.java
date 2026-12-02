package tn.esprit.gestionprojets.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String poste;

    // @ManyToOne : plusieurs employes appartiennent a UNE seule agence
    @ManyToOne
    private Agence agence;
}
