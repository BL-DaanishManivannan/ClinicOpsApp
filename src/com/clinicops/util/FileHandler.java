package com.clinicops.util;

import com.clinicops.model.Doctor;
import com.clinicops.model.Shift;
import com.clinicops.model.Specialization;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public static List<Doctor> importDoctorsFromCSV(String filePath) {
        List<Doctor> importedDoctors = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    // Skip header row: Name,Specialization,Experience,Shift
                    firstLine = false;
                    continue;
                }

                String[] values = line.split(",");
                if (values.length == 4) {
                    try {
                        String name = values[0].trim();
                        Specialization specialization = Specialization.valueOf(values[1].trim().toUpperCase());
                        int experience = Integer.parseInt(values[2].trim());
                        Shift shift = Shift.valueOf(values[3].trim().toUpperCase());

                        if (name.isEmpty() || experience < 0) {
                            System.out.println("Invalid row (empty name or negative experience): " + line);
                            continue;
                        }

                        Doctor doctor = new Doctor(name, specialization, experience, shift);
                        importedDoctors.add(doctor);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid data in row (enum/number format error): " + line);
                    }
                } else {
                    System.out.println("Invalid row format: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return importedDoctors;
    }
}
