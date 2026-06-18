package com.clinicops.model;

import java.time.LocalDate;

public class Appointment {
    private static int idCounter = 1;

    private final String id;
    private final String patientId;
    private final String doctorId;
    private final LocalDate appointmentDate;

    public Appointment(String patientId, String doctorId, LocalDate appointmentDate) {
        this.id = generateId();
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
    }

    public Appointment(String id, String patientId, String doctorId, LocalDate appointmentDate) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
    }

    private static synchronized String generateId() {
        return String.format("A%04d", idCounter++);
    }

    public static synchronized void updateIdCounter(int lastIdNum) {
        if (lastIdNum >= idCounter) {
            idCounter = lastIdNum + 1;
        }
    }

    public String getId() {
        return id;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id='" + id + '\'' +
                ", patientId='" + patientId + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", appointmentDate=" + appointmentDate +
                '}';
    }
}
