package com.clinicops.menu;

import com.clinicops.util.ScannerHelper;

public class FrontDeskMenu {
    public static void showMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Front Desk Executive Menu ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Book Appointment");
            System.out.println("3. Logout");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 3);
            switch (choice) {
                case 1:
                    System.out.println("Register Patient option selected (Placeholder).");
                    break;
                case 2:
                    System.out.println("Book Appointment option selected (Placeholder).");
                    break;
                case 3:
                    System.out.println("Logging out from Front Desk Executive...");
                    inMenu = false;
                    break;
            }
        }
    }
}
