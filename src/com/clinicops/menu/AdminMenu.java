package com.clinicops.menu;

import com.clinicops.model.Doctor;
import com.clinicops.model.Shift;
import com.clinicops.model.Specialization;
import com.clinicops.service.AuditService;
import com.clinicops.util.FileHandler;
import com.clinicops.util.ScannerHelper;

import java.util.ArrayList;
import java.util.List;

public class AdminMenu {
    private static final ArrayList<Doctor> doctors = new ArrayList<>();

    public static void loadDoctors(List<Doctor> loaded) {
        doctors.clear();
        doctors.addAll(loaded);
    }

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
                    bulkImportDoctors();
                    break;
                case 3:
                    AuditService.displayLogs();
                    break;
                case 4:
                    displayDoctors();
                    break;
                case 5:
                    System.out.println("Logging out from Admin...");
                    AuditService.logAction("Admin", "Logout", "Admin logged out");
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
        AuditService.logAction("Admin", "Doctor Entry", "Registered doctor: " + doctor.getId() + " (" + name + ")");
    }

    private static void bulkImportDoctors() {
        System.out.println("\n--- Bulk Doctor Import ---");
        String filePath = ScannerHelper.readString("Enter CSV file path (e.g., doctors.csv): ");
        List<Doctor> imported = FileHandler.importDoctorsFromCSV(filePath);
        
        if (!imported.isEmpty()) {
            doctors.addAll(imported);
            System.out.println(imported.size() + " doctors imported successfully!");
            AuditService.logAction("Admin", "Bulk Entry", "Imported " + imported.size() + " doctors from " + filePath);
        } else {
            System.out.println("No valid doctors were imported. Please check the file and format.");
        }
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
