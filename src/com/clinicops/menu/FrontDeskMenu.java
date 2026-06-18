package com.clinicops.menu;

import com.clinicops.model.Doctor;
import com.clinicops.model.Patient;
import com.clinicops.model.Specialization;
import com.clinicops.util.ScannerHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FrontDeskMenu {
    private static final ArrayList<Patient> patients = new ArrayList<>();

    public static ArrayList<Patient> getPatients() {
        return patients;
    }

    public static void showMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Front Desk Executive Menu ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Book Appointment");
            System.out.println("3. Display Patients");
            System.out.println("4. Search Doctors");
            System.out.println("5. Logout");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 5);
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    System.out.println("Book Appointment option selected (Placeholder).");
                    break;
                case 3:
                    displayPatients();
                    break;
                case 4:
                    searchDoctors();
                    break;
                case 5:
                    System.out.println("Logging out from Front Desk Executive...");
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
}
