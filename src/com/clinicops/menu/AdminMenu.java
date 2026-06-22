package com.clinicops.menu;

import com.clinicops.util.ScannerHelper;
import java.util.ArrayList;

public class AdminMenu {
    // Parallel ArrayLists for UC2 storing doctor info
    private static final ArrayList<String> doctorNames = new ArrayList<>();
    private static final ArrayList<String> doctorSpecializations = new ArrayList<>();
    private static final ArrayList<Integer> doctorExperiences = new ArrayList<>();
    private static final ArrayList<String> doctorShifts = new ArrayList<>();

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
        String specialization = ScannerHelper.readString("Enter Specialization: ");
        int experience = ScannerHelper.readInt("Enter Experience (in years): ", 0, 100);
        String shift = ScannerHelper.readString("Enter Shift: ");

        doctorNames.add(name);
        doctorSpecializations.add(specialization);
        doctorExperiences.add(experience);
        doctorShifts.add(shift);

        System.out.println("Doctor registered successfully!");
    }

    private static void displayDoctors() {
        System.out.println("\n--- Registered Doctors List ---");
        if (doctorNames.isEmpty()) {
            System.out.println("No doctors registered yet.");
            return;
        }
        for (int i = 0; i < doctorNames.size(); i++) {
            System.out.printf("Doctor #%d | Name: %s | Specialization: %s | Experience: %d years | Shift: %s\n",
                    (i + 1), doctorNames.get(i), doctorSpecializations.get(i), doctorExperiences.get(i), doctorShifts.get(i));
        }
    }
}
