package com.medical.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medecins")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medecin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "specialite", nullable = false, length = 100)
    private String specialite;

    @OneToMany(mappedBy = "medecin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RendezVous> rendezVous = new ArrayList<>();

    // Constructor without ID
    public Medecin(String nom, String email, String specialite) {
        this.nom = nom;
        this.email = email;
        this.specialite = specialite;
    }

    // Helper methods
    public void addRendezVous(RendezVous rdv) {
        rendezVous.add(rdv);
        rdv.setMedecin(this);
    }

    public void removeRendezVous(RendezVous rdv) {
        rendezVous.remove(rdv);
        rdv.setMedecin(null);
    }
}