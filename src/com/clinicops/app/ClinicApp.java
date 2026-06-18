package com.clinicops.app;

import com.clinicops.menu.AdminMenu;
import com.clinicops.menu.FrontDeskMenu;
import com.clinicops.util.ScannerHelper;

public class ClinicApp {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   Welcome to ClinicOps App      ");
        System.out.println("=================================");
        
        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Admin");
            System.out.println("2. Front Desk Executive");
            System.out.println("3. Exit");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 3);
            switch (choice) {
                case 1:
                    AdminMenu.showMenu();
                    break;
                case 2:
                    FrontDeskMenu.showMenu();
                    break;
                case 3:
                    System.out.println("Exiting ClinicOps App. Goodbye!");
                    running = false;
                    break;
            }
        }
    }
}
