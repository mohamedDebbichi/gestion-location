package tn.esprit.gestionprojets.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String marque;
    private String modele;

    @Enumerated(EnumType.STRING)
    private Categorie categorie;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    private double tarifJournalier;

    // @ManyToOne : plusieurs vehicules appartiennent a UNE seule agence
    @ManyToOne
    private Agence agence;

    // @ManyToMany : un vehicule peut avoir plusieurs equipements,
    // et un equipement (ex : siege bebe) peut etre installe sur plusieurs vehicules
    @ManyToMany
    @JoinTable(
            name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id"))
    private Set<Equipement> equipements = new HashSet<>();

    // Constructeur sans la liste d'equipements (utilise par DataInitializer)
    public Vehicule(Long id, String marque, String modele, Categorie categorie,
                    Statut statut, double tarifJournalier, Agence agence) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.categorie = categorie;
        this.statut = statut;
        this.tarifJournalier = tarifJournalier;
        this.agence = agence;
    }
}
