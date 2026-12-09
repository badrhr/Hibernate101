package com.medical.dao;

import com.medical.entity.Medecin;
import com.medical.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class MedecinDAO {

    // CREATE
    public Long persist(Medecin medecin) {
        
    }

    // READ
    public Optional<Medecin> find(Long id) {
       
    }

    public List<Medecin> findAll() {
       
    }

    public Optional<Medecin> findByEmail(String email) {
     
    }

    public List<Medecin> findBySpecialite(String specialite) {
       
    }

    public List<Medecin> findByNom(String nom) {
  
    }

    // Get all unique specialites
    public List<String> findAllSpecialites() {
       
    }

    // Get medecin with all rendez-vous
    public Optional<Medecin> findWithRendezVous(Long id) {
        
    }

    // Get medecin with full details (rendez-vous, patients, consultations)
    public Optional<Medecin> findWithFullDetails(Long id) {
       
    }

    // Count medecins
    public Long count() {
        
    }

    // Count by specialite
    public Long countBySpecialite(String specialite) {
       
    }

    // UPDATE
    public void update(Medecin medecin) {
       
    }

    public Medecin merge(Medecin medecin) {
         
    }

    // DELETE
    public boolean delete(Long id) {
       
    }

    public void remove(Medecin medecin) {
        
    }

    // Batch operations
    public void persistAll(List<Medecin> medecins) {
     
    }
}
