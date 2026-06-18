package com.clinicops.app;

import com.clinicops.menu.AdminMenu;
import com.clinicops.menu.FrontDeskMenu;
import com.clinicops.service.AuditService;
import com.clinicops.util.FileHandler;
import com.clinicops.util.ScannerHelper;

public class ClinicApp {

    public static void main(String[] args) {
        // UC12: Load persistence state
        AdminMenu.loadDoctors(FileHandler.loadDoctors());
        FrontDeskMenu.loadPatients(FileHandler.loadPatients());
        FrontDeskMenu.loadAppointments(FileHandler.loadAppointments());
        AuditService.loadLogs(FileHandler.loadAuditLogs());

        System.out.println("Welcome to ClinicOps - Clinic Management System");
        AuditService.logAction("System", "System Start", "ClinicOps application started");

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Front Desk Executive");
            System.out.println("3. Exit");
            
            int choice = ScannerHelper.readInt("Select your role: ", 1, 3);
            
            switch (choice) {
                case 1:
                    AuditService.logAction("Admin", "Login", "Admin logged into the system");
                    AdminMenu.showMenu();
                    break;
                case 2:
                    AuditService.logAction("FrontDesk", "Login", "Front Desk logged into the system");
                    FrontDeskMenu.showMenu();
                    break;
                case 3:
                    System.out.println("Exiting ClinicOps. Saving data...");
                    AuditService.logAction("System", "System Exit", "ClinicOps application terminated");
                    
                    // UC12: Save persistence state before exit
                    FileHandler.saveState(
                        AdminMenu.getDoctors(),
                        FrontDeskMenu.getPatients(),
                        FrontDeskMenu.getAppointments(),
                        AuditService.getLogs()
                    );
                    System.out.println("Data saved successfully. Goodbye!");
                    isRunning = false;
                    break;
            }
        }
    }
}
