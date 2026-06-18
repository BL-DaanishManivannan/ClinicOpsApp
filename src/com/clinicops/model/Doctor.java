package com.clinicops.model;

public class Doctor {
    private static int idCounter = 1;

    private final String id;
    private String name;
    private String specialization;
    private int experience;
    private String shift;

    public Doctor(String name, String specialization, int experience, String shift) {
        this.id = generateId();
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.shift = shift;
    }

    // Constructor with explicit ID (useful for imports/persistence later)
    public Doctor(String id, String name, String specialization, int experience, String shift) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.shift = shift;
    }

    private static synchronized String generateId() {
        return String.format("D%04d", idCounter++);
    }

    public static synchronized void updateIdCounter(int lastIdNum) {
        if (lastIdNum >= idCounter) {
            idCounter = lastIdNum + 1;
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", experience=" + experience +
                ", shift='" + shift + '\'' +
                '}';
    }
}
