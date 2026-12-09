package com.medical.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "consultations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_consultation", nullable = false)
    private LocalDate dateConsultation;

    @Column(name = "rapport_consultation", columnDefinition = "TEXT")
    private String rapportConsultation;

    @Column(name = "prix_consultation", nullable = false)
    private Double prixConsultation;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rendez_vous_id", nullable = false, unique = true)
    private RendezVous rendezVous;

    // Constructor without ID
    public Consultation(LocalDate dateConsultation, String rapportConsultation,
                        Double prixConsultation, RendezVous rendezVous) {
        this.dateConsultation = dateConsultation;
        this.rapportConsultation = rapportConsultation;
        this.prixConsultation = prixConsultation;
        this.rendezVous = rendezVous;
    }
}