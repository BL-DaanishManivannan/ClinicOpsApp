package com.clinicops.menu;

import com.clinicops.model.Patient;
import com.clinicops.util.ScannerHelper;

import java.util.ArrayList;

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
            System.out.println("4. Logout");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 4);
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
}
