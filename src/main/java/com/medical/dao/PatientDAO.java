package com.medical.dao;

import com.medical.entity.Patient;
import com.medical.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class PatientDAO {

    // CREATE
    public Long persist(Patient patient) {
        
    }

    // READ
    public Optional<Patient> find(Long id) {
       
    }

    public List<Patient> findAll() {
       
    }

    public Optional<Patient> findByEmail(String email) {
       
    }

    public List<Patient> findByNom(String nom) {
      
    }

    // Get patient with all rendez-vous (eager fetch)
    public Optional<Patient> findWithRendezVous(Long id) {
      
    }

    // Get patient with rendez-vous and consultations
    public Optional<Patient> findWithFullDetails(Long id) {
     
        }
    }

    // Count patients
    public Long count() {
      
    }

    // UPDATE
    public void update(Patient patient) {
      
    }

    public Patient merge(Patient patient) {
      
    }

    // DELETE
    public boolean delete(Long id) {
    
    }

    public void remove(Patient patient) {
     
    }

    // Batch operations
    public void persistAll(List<Patient> patients) {
       
    }
}
