package com.clinicops.util;

import com.clinicops.model.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FileHandler {

    private static final String DATA_DIR = "data/";
    private static final String DOCTORS_FILE = DATA_DIR + "doctors.txt";
    private static final String PATIENTS_FILE = DATA_DIR + "patients.txt";
    private static final String APPOINTMENTS_FILE = DATA_DIR + "appointments.txt";
    private static final String AUDIT_FILE = DATA_DIR + "audit_logs.txt";

    // --- Bulk Import (Original UC5) ---
    public static List<Doctor> importDoctorsFromCSV(String filePath) {
        List<Doctor> importedDoctors = new ArrayList<>();
        Set<String> uniqueKeys = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (firstLine) {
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
                            System.out.println("Skipping invalid row (empty name or negative experience): " + line);
                            continue;
                        }

                        String duplicateKey = name.toLowerCase() + "_" + experience + "_" + specialization.name();
                        if (uniqueKeys.contains(duplicateKey)) {
                            System.out.println("Skipping duplicate record: " + line);
                            continue;
                        }

                        uniqueKeys.add(duplicateKey);
                        Doctor doctor = new Doctor(name, specialization, experience, shift);
                        importedDoctors.add(doctor);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Skipping invalid data in row (enum/number format error): " + line);
                    }
                } else {
                    System.out.println("Skipping invalid row format: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return importedDoctors;
    }

    // --- Persistence: Save State ---
    public static void saveState(List<Doctor> doctors, List<Patient> patients, List<Appointment> appointments, List<AuditLog> auditLogs) {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            saveDoctors(doctors);
            savePatients(patients);
            saveAppointments(appointments);
            saveAuditLogs(auditLogs);
        } catch (IOException e) {
            System.out.println("Critical Error: Failed to save application state! " + e.getMessage());
        }
    }

    private static void saveDoctors(List<Doctor> doctors) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DOCTORS_FILE))) {
            for (Doctor d : doctors) {
                bw.write(String.join("|", d.getId(), d.getName(), d.getSpecialization().name(), String.valueOf(d.getExperience()), d.getShift().name()));
                bw.newLine();
            }
        }
    }

    private static void savePatients(List<Patient> patients) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATIENTS_FILE))) {
            for (Patient p : patients) {
                bw.write(String.join("|", p.getId(), p.getName(), p.getGender(), String.valueOf(p.getAge()), p.getMobileNumber()));
                bw.newLine();
            }
        }
    }

    private static void saveAppointments(List<Appointment> appointments) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(APPOINTMENTS_FILE))) {
            for (Appointment a : appointments) {
                String slotStr = a.getSlot().getStartTime().toString() + "," + a.getSlot().getEndTime().toString();
                bw.write(String.join("|", a.getId(), a.getPatientId(), a.getDoctorId(), a.getAppointmentDate().toString(), slotStr));
                bw.newLine();
            }
        }
    }

    private static void saveAuditLogs(List<AuditLog> auditLogs) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(AUDIT_FILE))) {
            for (AuditLog log : auditLogs) {
                bw.write(String.join("|", log.getTimestamp().toString(), log.getActor(), log.getAction(), log.getDetails()));
                bw.newLine();
            }
        }
    }

    // --- Persistence: Load State ---
    public static List<Doctor> loadDoctors() {
        List<Doctor> list = new ArrayList<>();
        File file = new File(DOCTORS_FILE);
        if (!file.exists()) return list;

        int maxId = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    Doctor d = new Doctor(parts[0], parts[1], Specialization.valueOf(parts[2]), Integer.parseInt(parts[3]), Shift.valueOf(parts[4]));
                    list.add(d);
                    maxId = Math.max(maxId, Integer.parseInt(parts[0].substring(1)));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading doctors: " + e.getMessage());
        }
        Doctor.updateIdCounter(maxId);
        return list;
    }

    public static List<Patient> loadPatients() {
        List<Patient> list = new ArrayList<>();
        File file = new File(PATIENTS_FILE);
        if (!file.exists()) return list;

        int maxId = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    Patient p = new Patient(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]), parts[4]);
                    list.add(p);
                    maxId = Math.max(maxId, Integer.parseInt(parts[0].substring(1)));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading patients: " + e.getMessage());
        }
        Patient.updateIdCounter(maxId);
        return list;
    }

    public static List<Appointment> loadAppointments() {
        List<Appointment> list = new ArrayList<>();
        File file = new File(APPOINTMENTS_FILE);
        if (!file.exists()) return list;

        int maxId = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String[] slotParts = parts[4].split(",");
                    Slot slot = new Slot(LocalTime.parse(slotParts[0]), LocalTime.parse(slotParts[1]));
                    Appointment a = new Appointment(parts[0], parts[1], parts[2], LocalDate.parse(parts[3]), slot);
                    list.add(a);
                    maxId = Math.max(maxId, Integer.parseInt(parts[0].substring(1)));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading appointments: " + e.getMessage());
        }
        Appointment.updateIdCounter(maxId);
        return list;
    }

    public static List<AuditLog> loadAuditLogs() {
        List<AuditLog> list = new ArrayList<>();
        File file = new File(AUDIT_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    AuditLog log = new AuditLog(LocalDateTime.parse(parts[0]), parts[1], parts[2], parts[3]);
                    list.add(log);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading audit logs: " + e.getMessage());
        }
        return list;
    }
}
