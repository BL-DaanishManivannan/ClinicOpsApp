package com.clinicops.menu;

import com.clinicops.model.Doctor;
import com.clinicops.model.Shift;
import com.clinicops.model.Specialization;
import com.clinicops.util.ScannerHelper;
import java.util.ArrayList;

public class AdminMenu {
    private static final ArrayList<Doctor> doctors = new ArrayList<>();

    public static ArrayList<Doctor> getDoctors() {
        return doctors;
    }

    public static void showMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Doctor Entry");
            System.out.println("2. Bulk Entry");
            System.out.println("3. Audit Logs");
            System.out.println("4. Display Doctors");
            System.out.println("5. Logout");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 5);
            switch (choice) {
                case 1:
                    registerDoctor();
                    break;
                case 2:
                    System.out.println("Bulk Entry option selected (Placeholder).");
                    break;
                case 3:
                    System.out.println("Audit Logs option selected (Placeholder).");
                    break;
                case 4:
                    displayDoctors();
                    break;
                case 5:
                    System.out.println("Logging out from Admin...");
                    inMenu = false;
                    break;
            }
        }
    }

    private static void registerDoctor() {
        System.out.println("\n--- Doctor Registration ---");
        String name = ScannerHelper.readString("Enter Doctor Name: ");
        Specialization specialization = ScannerHelper.readEnum("Select Specialization: ", Specialization.class);
        int experience = ScannerHelper.readInt("Enter Experience (in years): ", 0, 100);
        Shift shift = ScannerHelper.readEnum("Select Shift: ", Shift.class);

        Doctor doctor = new Doctor(name, specialization, experience, shift);
        doctors.add(doctor);

        System.out.println("Doctor registered successfully! ID Assigned: " + doctor.getId());
    }

    private static void displayDoctors() {
        System.out.println("\n--- Registered Doctors List ---");
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered yet.");
            return;
        }
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }
}
