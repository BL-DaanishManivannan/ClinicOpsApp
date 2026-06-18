package com.clinicops.menu;

import com.clinicops.util.ScannerHelper;

public class AdminMenu {
    public static void showMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Doctor Entry");
            System.out.println("2. Bulk Entry");
            System.out.println("3. Audit Logs");
            System.out.println("4. Logout");
            
            int choice = ScannerHelper.readInt("Select an option: ", 1, 4);
            switch (choice) {
                case 1:
                    System.out.println("Doctor Entry option selected (Placeholder).");
                    break;
                case 2:
                    System.out.println("Bulk Entry option selected (Placeholder).");
                    break;
                case 3:
                    System.out.println("Audit Logs option selected (Placeholder).");
                    break;
                case 4:
                    System.out.println("Logging out from Admin...");
                    inMenu = false;
                    break;
            }
        }
    }
}
