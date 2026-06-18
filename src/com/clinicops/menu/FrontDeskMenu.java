package com.clinicops.menu;

import com.clinicops.model.Appointment;
import com.clinicops.model.Doctor;
import com.clinicops.model.Patient;
import com.clinicops.model.Slot;
import com.clinicops.model.Specialization;
import com.clinicops.service.AuditService;
import com.clinicops.util.ScannerHelper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FrontDeskMenu {
    private static final ArrayList<Patient> patients = new ArrayList<>();
    private static final ArrayList<Appointment> appointments = new ArrayList<>();

    public static void loadPatients(List<Patient> loaded) {
        patients.clear();
        patients.addAll(loaded);
    }

    public static void loadAppointments(List<Appointment> loaded) {
        appointments.clear();
        appointments.addAll(loaded);
    }

    public static ArrayList<Patient> getPatients() {
        return patients;
    }

    public static ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    public static void showMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Front Desk Executive Menu ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Book Appointment");
            System.out.println("3. Display Patients");
            System.out.println("4. Search Doctors");
            System.out.println("5. Patient Appointment History");
            System.out.println("6. Logout");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 6);
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    bookAppointment();
                    break;
                case 3:
                    displayPatients();
                    break;
                case 4:
                    searchDoctors();
                    break;
                case 5:
                    patientAppointmentHistory();
                    break;
                case 6:
                    System.out.println("Logging out from Front Desk Executive...");
                    AuditService.logAction("FrontDesk", "Logout", "Front Desk logged out");
                    inMenu = false;
                    break;
            }
        }
    }

    private static void registerPatient() {
        System.out.println("\n--- Patient Registration ---");
        String name = ScannerHelper.readString("Enter Patient Name: ");
        String gender = ScannerHelper.readString("Enter Gender: ");
        int age = ScannerHelper.readInt("Enter Age: ", 0, 150);
        String mobileNumber = ScannerHelper.readIndianMobileNumber("Enter 10-digit Indian Mobile Number: ");

        Patient patient = new Patient(name, gender, age, mobileNumber);
        patients.add(patient);

        System.out.println("Patient registered successfully! ID Assigned: " + patient.getId());
        AuditService.logAction("FrontDesk", "Patient Registration", "Registered patient: " + patient.getId() + " (" + name + ")");
    }

    private static void displayPatients() {
        System.out.println("\n--- Registered Patients List ---");
        if (patients.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    private static void searchDoctors() {
        System.out.println("\n--- Search Doctors ---");
        Specialization targetSpec = ScannerHelper.readEnum("Select Specialization to search: ", Specialization.class);
        
        List<Doctor> allDoctors = AdminMenu.getDoctors();
        List<Doctor> matched = allDoctors.stream()
                .filter(d -> d.getSpecialization() == targetSpec)
                .collect(Collectors.toList());
                
        System.out.println("\nSearch Results for " + targetSpec.name() + ":");
        if (matched.isEmpty()) {
            System.out.println("No doctors found with this specialization.");
        } else {
            for (Doctor d : matched) {
                System.out.println(d);
            }
        }
    }

    private static void bookAppointment() {
        System.out.println("\n--- Book Appointment ---");
        
        if (patients.isEmpty()) {
            System.out.println("No registered patients found. Please register a patient first.");
            return;
        }
        
        if (AdminMenu.getDoctors().isEmpty()) {
            System.out.println("No registered doctors found. Cannot book appointment.");
            return;
        }

        // Display and select Patient
        displayPatients();
        String patientId = ScannerHelper.readString("Enter Patient ID to book for: ");
        boolean patientExists = patients.stream().anyMatch(p -> p.getId().equalsIgnoreCase(patientId));
        if (!patientExists) {
            System.out.println("Error: Patient ID not found.");
            return;
        }

        // Display and select Doctor
        System.out.println("\n--- Available Doctors ---");
        for (Doctor d : AdminMenu.getDoctors()) {
            System.out.println(d);
        }
        String doctorId = ScannerHelper.readString("Enter Doctor ID to book with: ");
        Doctor selectedDoctor = AdminMenu.getDoctors().stream()
                .filter(d -> d.getId().equalsIgnoreCase(doctorId))
                .findFirst()
                .orElse(null);

        if (selectedDoctor == null) {
            System.out.println("Error: Doctor ID not found.");
            return;
        }

        // Read Date
        LocalDate appointmentDate = ScannerHelper.readDate("Enter Appointment Date");

        // Slot Management
        List<Slot> dailySlots = selectedDoctor.getDailySlots();
        List<Slot> availableSlots = new ArrayList<>();
        
        for (Slot slot : dailySlots) {
            boolean isBooked = appointments.stream().anyMatch(a -> 
                a.getDoctorId().equalsIgnoreCase(selectedDoctor.getId()) &&
                a.getAppointmentDate().equals(appointmentDate) &&
                a.getSlot().equals(slot)
            );
            if (!isBooked) {
                availableSlots.add(slot);
            }
        }

        if (availableSlots.isEmpty()) {
            System.out.println("No available slots for Doctor " + selectedDoctor.getName() + " on " + appointmentDate);
            return;
        }

        System.out.println("\n--- Available Slots ---");
        for (int i = 0; i < availableSlots.size(); i++) {
            System.out.println((i + 1) + ". " + availableSlots.get(i).toString());
        }

        int slotChoice = ScannerHelper.readInt("Select a slot: ", 1, availableSlots.size());
        Slot selectedSlot = availableSlots.get(slotChoice - 1);

        // Book Appointment
        Appointment appointment = new Appointment(patientId.toUpperCase(), selectedDoctor.getId(), appointmentDate, selectedSlot);
        appointments.add(appointment);
        
        System.out.println("Appointment booked successfully! Appointment ID: " + appointment.getId() + " at " + selectedSlot.toString());
        AuditService.logAction("FrontDesk", "Appointment Booking", "Booked appointment " + appointment.getId() + " for Patient " + patientId + " with Doctor " + doctorId);
    }

    private static void patientAppointmentHistory() {
        System.out.println("\n--- Patient Appointment History ---");
        if (patients.isEmpty()) {
            System.out.println("No registered patients found.");
            return;
        }

        displayPatients();
        String patientId = ScannerHelper.readString("Enter Patient ID to view history: ");
        Patient selectedPatient = patients.stream()
                .filter(p -> p.getId().equalsIgnoreCase(patientId))
                .findFirst()
                .orElse(null);

        if (selectedPatient == null) {
            System.out.println("Error: Patient ID not found.");
            return;
        }

        List<Appointment> patAppointments = appointments.stream()
                .filter(a -> a.getPatientId().equalsIgnoreCase(selectedPatient.getId()))
                .collect(Collectors.toList());

        System.out.println("\nAppointment History for Patient " + selectedPatient.getName() + ":");
        if (patAppointments.isEmpty()) {
            System.out.println("No appointments booked for this patient.");
        } else {
            for (Appointment a : patAppointments) {
                System.out.println(a);
            }
        }
        AuditService.logAction("FrontDesk", "View Report", "Viewed appointment history for patient " + selectedPatient.getId());
    }
}
