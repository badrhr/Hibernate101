package com.medical.utils;

import com.medical.entity.Consultation;
import com.medical.entity.Medecin;
import com.medical.entity.Patient;
import com.medical.entity.RendezVous;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            Configuration configuration = new Configuration();

            // Add annotated classes
            configuration.addAnnotatedClass(Patient.class);
            configuration.addAnnotatedClass(Medecin.class);
            configuration.addAnnotatedClass(RendezVous.class);
            configuration.addAnnotatedClass(Consultation.class);

            // Build session factory
            sessionFactory = configuration.buildSessionFactory();

            System.out.println("SessionFactory created successfully!");

        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}