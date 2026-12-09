package com.medical.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "rendez_vous")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_rdv", nullable = false)
    private LocalDate dateRDV;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    @OneToOne(mappedBy = "rendezVous", cascade = CascadeType.ALL, orphanRemoval = true)
    private Consultation consultation;

    // Constructor without ID
    public RendezVous(LocalDate dateRDV, Patient patient, Medecin medecin) {
        this.dateRDV = dateRDV;
        this.patient = patient;
        this.medecin = medecin;
    }

    // Helper methods
    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
        if (consultation != null) {
            consultation.setRendezVous(this);
        }
    }
}