package com.medical.dao;

import com.medical.entity.Consultation;
import com.medical.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ConsultationDAO {

    // CREATE
    public Long persist(Consultation consultation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(consultation);
            transaction.commit();
            return consultation.getId();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error persisting consultation", e);
        }
    }

    // READ
    public Optional<Consultation> find(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Consultation consultation = session.find(Consultation.class, id);
            return Optional.ofNullable(consultation);
        }
    }

    // Get with rendez-vous details
    public Optional<Consultation> findWithDetails(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c " +
                            "LEFT JOIN FETCH c.rendezVous r " +
                            "LEFT JOIN FETCH r.patient " +
                            "LEFT JOIN FETCH r.medecin " +
                            "WHERE c.id = :id",
                    Consultation.class
            );
            query.setParameter("id", id);
            return query.uniqueResultOptional();
        }
    }

    public List<Consultation> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Consultation c LEFT JOIN FETCH c.rendezVous",
                    Consultation.class
            ).list();
        }
    }

    public Optional<Consultation> findByRendezVous(Long rendezVousId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c WHERE c.rendezVous.id = :rendezVousId",
                    Consultation.class
            );
            query.setParameter("rendezVousId", rendezVousId);
            return query.uniqueResultOptional();
        }
    }

    public List<Consultation> findByDate(LocalDate date) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c " +
                            "LEFT JOIN FETCH c.rendezVous " +
                            "WHERE c.dateConsultation = :date",
                    Consultation.class
            );
            query.setParameter("date", date);
            return query.list();
        }
    }

    public List<Consultation> findByDateRange(LocalDate startDate, LocalDate endDate) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c " +
                            "LEFT JOIN FETCH c.rendezVous " +
                            "WHERE c.dateConsultation BETWEEN :startDate AND :endDate " +
                            "ORDER BY c.dateConsultation DESC",
                    Consultation.class
            );
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.list();
        }
    }

    public List<Consultation> findByPatient(Long patientId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c " +
                            "JOIN FETCH c.rendezVous r " +
                            "WHERE r.patient.id = :patientId " +
                            "ORDER BY c.dateConsultation DESC",
                    Consultation.class
            );
            query.setParameter("patientId", patientId);
            return query.list();
        }
    }

    public List<Consultation> findByMedecin(Long medecinId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c " +
                            "JOIN FETCH c.rendezVous r " +
                            "WHERE r.medecin.id = :medecinId " +
                            "ORDER BY c.dateConsultation DESC",
                    Consultation.class
            );
            query.setParameter("medecinId", medecinId);
            return query.list();
        }
    }

    // Statistics
    public Double getTotalRevenue() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                    "SELECT SUM(c.prixConsultation) FROM Consultation c",
                    Double.class
            );
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        }
    }

    public Double getRevenueByMedecin(Long medecinId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                    "SELECT SUM(c.prixConsultation) FROM Consultation c " +
                            "WHERE c.rendezVous.medecin.id = :medecinId",
                    Double.class
            );
            query.setParameter("medecinId", medecinId);
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        }
    }

    public Long countConsultationsByMedecin(Long medecinId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(c) FROM Consultation c " +
                            "WHERE c.rendezVous.medecin.id = :medecinId",
                    Long.class
            );
            query.setParameter("medecinId", medecinId);
            return query.uniqueResult();
        }
    }

    // UPDATE
    public void update(Consultation consultation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(consultation);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error updating consultation", e);
        }
    }

    public Consultation merge(Consultation consultation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Consultation merged = session.merge(consultation);
            transaction.commit();
            return merged;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error merging consultation", e);
        }
    }

    // DELETE
    public boolean delete(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Consultation consultation = session.find(Consultation.class, id);
            if (consultation != null) {
                session.remove(consultation);
                transaction.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error deleting consultation", e);
        }
    }

    public void remove(Consultation consultation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(session.contains(consultation) ? consultation : session.merge(consultation));
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error removing consultation", e);
        }
    }


    // Find consultations by price range
    public List<Consultation> findByPriceRange(Double minPrice, Double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Consultation> query = session.createQuery(
                    "FROM Consultation c " +
                            "WHERE c.prixConsultation BETWEEN :minPrice AND :maxPrice " +
                            "ORDER BY c.prixConsultation DESC",
                    Consultation.class
            );
            query.setParameter("minPrice", minPrice);
            query.setParameter("maxPrice", maxPrice);
            return query.list();
        }
    }



    public Double getRevenueByDateRange(LocalDate startDate, LocalDate endDate) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                    "SELECT SUM(c.prixConsultation) FROM Consultation c " +
                            "WHERE c.dateConsultation BETWEEN :startDate AND :endDate",
                    Double.class
            );
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        }
    }

    public Double getAveragePrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                    "SELECT AVG(c.prixConsultation) FROM Consultation c",
                    Double.class
            );
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        }
    }



    public Long countConsultationsByPatient(Long patientId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(c) FROM Consultation c " +
                            "WHERE c.rendezVous.patient.id = :patientId",
                    Long.class
            );
            query.setParameter("patientId", patientId);
            return query.uniqueResult();
        }
    }

    public Long count() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(c) FROM Consultation c", Long.class
            );
            return query.uniqueResult();
        }
    }





    // Batch operations
    public void persistAll(List<Consultation> consultations) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            for (int i = 0; i < consultations.size(); i++) {
                session.persist(consultations.get(i));
                if (i % 20 == 0) {
                    session.flush();
                    session.clear();
                }
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error persisting consultations batch", e);
        }
    }
}