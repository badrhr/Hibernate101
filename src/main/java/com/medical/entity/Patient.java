package com.medical.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<RendezVous> rendezVous = new ArrayList<>();

    // Constructor without ID
    public Patient(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }

    // Helper methods
    public void addRendezVous(RendezVous rdv) {
        rendezVous.add(rdv);
        rdv.setPatient(this);
    }

    public void removeRendezVous(RendezVous rdv) {
        rendezVous.remove(rdv);
        rdv.setPatient(null);
    }
}