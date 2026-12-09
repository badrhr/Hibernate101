package com.medical;

import com.medical.dao.*;
import com.medical.entity.*;
import com.medical.utils.HibernateUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        try {
            System.out.println("=".repeat(80));
            System.out.println(" MEDICAL APPOINTMENT MANAGEMENT SYSTEM");
            System.out.println("=".repeat(80));

            // Initialize DAOs
            PatientDAO patientDAO = new PatientDAO();
            MedecinDAO medecinDAO = new MedecinDAO();
            RendezVousDAO rendezVousDAO = new RendezVousDAO();
            ConsultationDAO consultationDAO = new ConsultationDAO();

            // ============================================================
            // CREATE OPERATIONS
            // ============================================================
            System.out.println("\n CREATE OPERATIONS");
            System.out.println("-".repeat(80));

            // Create Patients
            System.out.println("\n Creating Patients...");
            Patient patient1 = new Patient("Ahmed Bennani", "ahmed.bennani@email.com");
            Patient patient2 = new Patient("Fatima Alaoui", "fatima.alaoui@email.com");
            Patient patient3 = new Patient("Karim El Fassi", "karim.elfassi@email.com");

            Long p1Id = patientDAO.persist(patient1);
            Long p2Id = patientDAO.persist(patient2);
            Long p3Id = patientDAO.persist(patient3);

            System.out.println(" Created patient: " + patient1.getNom() + " (ID: " + p1Id + ")");
            System.out.println(" Created patient: " + patient2.getNom() + " (ID: " + p2Id + ")");
            System.out.println(" Created patient: " + patient3.getNom() + " (ID: " + p3Id + ")");

            // Create Medecins
            System.out.println("\n Creating Doctors...");
            Medecin medecin1 = new Medecin("Dr. Hassan Alami", "h.alami@clinic.com", "Cardiologue");
            Medecin medecin2 = new Medecin("Dr. Sara Bennani", "s.bennani@clinic.com", "Dentiste");
            Medecin medecin3 = new Medecin("Dr. Youssef Tazi", "y.tazi@clinic.com", "Généraliste");

            Long m1Id = medecinDAO.persist(medecin1);
            Long m2Id = medecinDAO.persist(medecin2);
            Long m3Id = medecinDAO.persist(medecin3);

            System.out.println(" Created doctor: " + medecin1.getNom() + " - " + medecin1.getSpecialite() + " (ID: " + m1Id + ")");
            System.out.println(" Created doctor: " + medecin2.getNom() + " - " + medecin2.getSpecialite() + " (ID: " + m2Id + ")");
            System.out.println(" Created doctor: " + medecin3.getNom() + " - " + medecin3.getSpecialite() + " (ID: " + m3Id + ")");

            // Create Rendez-vous
            System.out.println("\n Creating Appointments...");
            RendezVous rdv1 = new RendezVous(LocalDate.now().plusDays(7), patient1, medecin1);
            RendezVous rdv2 = new RendezVous(LocalDate.now().plusDays(10), patient2, medecin2);
            RendezVous rdv3 = new RendezVous(LocalDate.now().plusDays(14), patient1, medecin3);
            RendezVous rdv4 = new RendezVous(LocalDate.now().minusDays(5), patient3, medecin1);

            Long rdv1Id = rendezVousDAO.persist(rdv1);
            Long rdv2Id = rendezVousDAO.persist(rdv2);
            Long rdv3Id = rendezVousDAO.persist(rdv3);
            Long rdv4Id = rendezVousDAO.persist(rdv4);

            System.out.println(" Appointment created: " + patient1.getNom() + " with " + medecin1.getNom() + " on " + rdv1.getDateRDV());
            System.out.println(" Appointment created: " + patient2.getNom() + " with " + medecin2.getNom() + " on " + rdv2.getDateRDV());
            System.out.println(" Appointment created: " + patient1.getNom() + " with " + medecin3.getNom() + " on " + rdv3.getDateRDV());
            System.out.println(" Appointment created: " + patient3.getNom() + " with " + medecin1.getNom() + " on " + rdv4.getDateRDV());

            // Create Consultations
            System.out.println("\n Creating Consultations...");
            Consultation consultation1 = new Consultation(
                    LocalDate.now().minusDays(5),
                    "Examen cardiologique complet. Tension artérielle normale. ECG normal.",
                    250.0,
                    rdv4
            );

            Consultation consultation2 = new Consultation(
                    LocalDate.now(),
                    "Contrôle dentaire de routine. Détartrage effectué.",
                    150.0,
                    rdv2
            );

            Long c1Id = consultationDAO.persist(consultation1);
            Long c2Id = consultationDAO.persist(consultation2);

            System.out.println(" Consultation created for appointment #" + rdv4Id + " - Price: " + consultation1.getPrixConsultation() + " DH");
            System.out.println(" Consultation created for appointment #" + rdv2Id + " - Price: " + consultation2.getPrixConsultation() + " DH");

            // ============================================================
            // READ OPERATIONS
            // ============================================================
            System.out.println("\n\n READ OPERATIONS");
            System.out.println("-".repeat(80));

            // Find all patients
            System.out.println("\n All Patients:");
            List<Patient> allPatients = patientDAO.findAll();
            allPatients.forEach(p ->
                    System.out.println("  • " + p.getNom() + " - " + p.getEmail())
            );

            // Find all medecins
            System.out.println("\n All Doctors:");
            List<Medecin> allMedecins = medecinDAO.findAll();
            allMedecins.forEach(m ->
                    System.out.println("  • " + m.getNom() + " - " + m.getSpecialite() + " - " + m.getEmail())
            );

            // Find medecins by specialite
            System.out.println("\n Cardiologists:");
            List<Medecin> cardiologues = medecinDAO.findBySpecialite("Cardiologue");
            cardiologues.forEach(m ->
                    System.out.println("  • " + m.getNom())
            );

            // Find all specialites
            System.out.println("\n All Specialties:");
            List<String> specialites = medecinDAO.findAllSpecialites();
            specialites.forEach(s ->
                    System.out.println("  • " + s)
            );

            // Find rendez-vous by patient
            System.out.println("\n Appointments for " + patient1.getNom() + ":");
            List<RendezVous> patientRdvs = rendezVousDAO.findByPatient(p1Id);
            patientRdvs.forEach(r ->
                    System.out.println("  • " + r.getDateRDV() + " with Dr. " + r.getMedecin().getNom())
            );

            // Find rendez-vous by medecin
            System.out.println("\n Appointments for " + medecin1.getNom() + ":");
            List<RendezVous> medecinRdvs = rendezVousDAO.findByMedecin(m1Id);
            medecinRdvs.forEach(r ->
                    System.out.println("  • " + r.getDateRDV() + " with " + r.getPatient().getNom())
            );

            // Find upcoming appointments
            System.out.println("\n Upcoming Appointments:");
            List<RendezVous> upcomingRdvs = rendezVousDAO.findUpcoming();
            upcomingRdvs.forEach(r ->
                    System.out.println("  • " + r.getDateRDV() + ": " + r.getPatient().getNom() +
                            " → " + r.getMedecin().getNom())
            );

            // Find past appointments
            System.out.println("\n Past Appointments:");
            List<RendezVous> pastRdvs = rendezVousDAO.findPast();
            pastRdvs.forEach(r ->
                    System.out.println("  • " + r.getDateRDV() + ": " + r.getPatient().getNom() +
                            " → " + r.getMedecin().getNom())
            );

            // Find consultations by medecin
            System.out.println("\n Consultations by " + medecin1.getNom() + ":");
            List<Consultation> medecinConsults = consultationDAO.findByMedecin(m1Id);
            medecinConsults.forEach(c ->
                    System.out.println("  • " + c.getDateConsultation() + " - " +
                            c.getPrixConsultation() + " DH - " + c.getRapportConsultation())
            );

            // Find consultations by patient
            System.out.println("\n Consultations for " + patient1.getNom() + ":");
            List<Consultation> patientConsults = consultationDAO.findByPatient(p1Id);
            if (patientConsults.isEmpty()) {
                System.out.println("  • No consultations yet");
            } else {
                patientConsults.forEach(c ->
                        System.out.println("  • " + c.getDateConsultation() + " - " + c.getPrixConsultation() + " DH")
                );
            }

            // Find appointments without consultation
            System.out.println("\n Appointments Without Consultation:");
            List<RendezVous> rdvsWithoutConsult = rendezVousDAO.findWithoutConsultation();
            rdvsWithoutConsult.forEach(r ->
                    System.out.println("  • " + r.getDateRDV() + ": " + r.getPatient().getNom() +
                            " with " + r.getMedecin().getNom())
            );

            // ============================================================
            // UPDATE OPERATIONS
            // ============================================================
            System.out.println("\n\n UPDATE OPERATIONS");
            System.out.println("-".repeat(80));

            // Update patient email
            System.out.println("\n Updating patient email...");
            Optional<Patient> patientToUpdate = patientDAO.find(p1Id);
            if (patientToUpdate.isPresent()) {
                Patient p = patientToUpdate.get();
                String oldEmail = p.getEmail();
                p.setEmail("ahmed.bennani.updated@email.com");
                patientDAO.update(p);
                System.out.println(" Updated email: " + oldEmail + " → " + p.getEmail());
            }

            // Update medecin specialite
            System.out.println("\n Updating doctor specialty...");
            Optional<Medecin> medecinToUpdate = medecinDAO.find(m1Id);
            if (medecinToUpdate.isPresent()) {
                Medecin m = medecinToUpdate.get();
                String oldSpec = m.getSpecialite();
                m.setSpecialite("Cardiologue Senior");
                medecinDAO.update(m);
                System.out.println(" Updated specialty: " + oldSpec + " → " + m.getSpecialite());
            }

            // Update consultation
            System.out.println("\n Updating consultation...");
            Optional<Consultation> consultToUpdate = consultationDAO.find(c1Id);
            if (consultToUpdate.isPresent()) {
                Consultation c = consultToUpdate.get();
                c.setRapportConsultation(c.getRapportConsultation() + " Suivi recommandé dans 6 mois.");
                c.setPrixConsultation(300.0);
                consultationDAO.update(c);
                System.out.println(" Consultation updated - New price: " + c.getPrixConsultation() + " DH");
            }

            // ============================================================
            // STATISTICS & ANALYTICS
            // ============================================================
            System.out.println("\n\n STATISTICS & ANALYTICS");
            System.out.println("-".repeat(80));

            // Patient statistics
            System.out.println("\n Patient Statistics:");
            Long totalPatients = patientDAO.count();
            System.out.println("  • Total Patients: " + totalPatients);

            // Medecin statistics
            System.out.println("\n Doctor Statistics:");
            Long totalMedecins = medecinDAO.count();
            System.out.println("  • Total Doctors: " + totalMedecins);
            for (String spec : specialites) {
                Long count = medecinDAO.countBySpecialite(spec);
                System.out.println("  • " + spec + ": " + count);
            }

            // Appointment statistics
            System.out.println("\n Appointment Statistics:");
            Long totalRdvs = rendezVousDAO.count();
            System.out.println("  • Total Appointments: " + totalRdvs);
            System.out.println("  • Upcoming: " + upcomingRdvs.size());
            System.out.println("  • Past: " + pastRdvs.size());
            System.out.println("  • Without Consultation: " + rdvsWithoutConsult.size());

            // Consultation statistics
            System.out.println("\n Consultation Statistics:");
            Long totalConsultations = consultationDAO.count();
            Double totalRevenue = consultationDAO.getTotalRevenue();
            Double avgPrice = consultationDAO.getAveragePrice();
            System.out.println("  • Total Consultations: " + totalConsultations);
            System.out.println("  • Total Revenue: " + String.format("%.2f", totalRevenue) + " DH");
            System.out.println("  • Average Price: " + String.format("%.2f", avgPrice) + " DH");

            // Revenue by doctor
            System.out.println("\n Revenue by Doctor:");
            for (Medecin m : allMedecins) {
                Double revenue = consultationDAO.getRevenueByMedecin(m.getId());
                Long consultCount = consultationDAO.countConsultationsByMedecin(m.getId());
                System.out.println("  • " + m.getNom() + ": " + String.format("%.2f", revenue) +
                        " DH (" + consultCount + " consultations)");
            }

            // Find detailed appointment with all relations
            System.out.println("\n\n DETAILED APPOINTMENT VIEW");
            System.out.println("-".repeat(80));
            Optional<RendezVous> detailedRdv = rendezVousDAO.findWithDetails(rdv4Id);
            if (detailedRdv.isPresent()) {
                RendezVous rdv = detailedRdv.get();
                System.out.println("\n Appointment #" + rdv.getId());
                System.out.println("  Date: " + rdv.getDateRDV());
                System.out.println("  Patient: " + rdv.getPatient().getNom() + " (" + rdv.getPatient().getEmail() + ")");
                System.out.println("  Doctor: " + rdv.getMedecin().getNom() + " - " + rdv.getMedecin().getSpecialite());
                if (rdv.getConsultation() != null) {
                    Consultation c = rdv.getConsultation();
                    System.out.println("  Consultation:");
                    System.out.println("    - Date: " + c.getDateConsultation());
                    System.out.println("    - Price: " + c.getPrixConsultation() + " DH");
                    System.out.println("    - Report: " + c.getRapportConsultation());
                } else {
                    System.out.println("  Consultation: Not completed yet");
                }
            }

            // ============================================================
            // DELETE OPERATIONS (Optional - commented out by default)
            // ============================================================
            System.out.println("\n\n DELETE OPERATIONS (Demo - Not Executed)");
            System.out.println("-".repeat(80));
            System.out.println("  Uncomment the code below to test delete operations");

            /*
            // Delete a consultation
            System.out.println("\n Deleting consultation...");
            boolean deleted = consultationDAO.delete(c2Id);
            System.out.println(" Consultation deleted: " + deleted);

            // Delete an appointment
            System.out.println("\n Deleting appointment...");
            boolean rdvDeleted = rendezVousDAO.delete(rdv3Id);
            System.out.println(" Appointment deleted: " + rdvDeleted);
            */

            // ============================================================
            // FINAL SUMMARY
            // ============================================================
            System.out.println("\n\n" + "=".repeat(80));
            System.out.println(" DEMO COMPLETED SUCCESSFULLY!");
            System.out.println("=".repeat(80));
            System.out.println(" Final Summary:");
            System.out.println("  • Patients: " + patientDAO.count());
            System.out.println("  • Doctors: " + medecinDAO.count());
            System.out.println("  • Appointments: " + rendezVousDAO.count());
            System.out.println("  • Consultations: " + consultationDAO.count());
            System.out.println("  • Total Revenue: " + String.format("%.2f", consultationDAO.getTotalRevenue()) + " DH");
            System.out.println("=".repeat(80));

        } catch (Exception e) {
            System.err.println("\n ERROR OCCURRED:");
            e.printStackTrace();
        } finally {
            // Shutdown Hibernate
            System.out.println("\n Closing database connection...");
            HibernateUtil.shutdown();
            System.out.println(" Application terminated successfully!");
        }
    }
}