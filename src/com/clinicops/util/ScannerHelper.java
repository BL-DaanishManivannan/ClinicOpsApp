package com.clinicops.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ScannerHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }
            return input.trim();
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                int val = Integer.parseInt(input.trim());
                if (val < min || val > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static <T extends Enum<T>> T readEnum(String prompt, Class<T> enumClass) {
        T[] constants = enumClass.getEnumConstants();
        System.out.println(prompt);
        for (int i = 0; i < constants.length; i++) {
            System.out.println((i + 1) + ". " + constants[i].name());
        }
        int selection = readInt("Select an option: ", 1, constants.length);
        return constants[selection - 1];
    }

    public static String readIndianMobileNumber(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (input.matches("^[6-9]\\d{9}$")) {
                return input;
            }
            System.out.println("Invalid mobile number! Must be a 10-digit Indian mobile number starting with 6-9.");
        }
    }

    public static LocalDate readDate(String prompt) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {
            String input = readString(prompt + " (YYYY-MM-DD): ");
            try {
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }
}
