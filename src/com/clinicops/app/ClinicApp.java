package com.clinicops.app;

import java.util.Scanner;

public class ClinicApp {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   Welcome to ClinicOps App      ");
        System.out.println("=================================");
        
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            System.out.println("\n--- Main Menu (UC0 Bootstrap) ---");
            System.out.println("1. Exit");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine();
            if ("1".equals(choice)) {
                System.out.println("Exiting ClinicOps App. Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid option. Choose 1 to exit in UC0.");
            }
        }
        scanner.close();
    }
}
