package com.clinicops.model;

public class Doctor {
    private static int idCounter = 1;

    private final String id;
    private String name;
    private Specialization specialization;
    private int experience;
    private Shift shift;

    public Doctor(String name, Specialization specialization, int experience, Shift shift) {
        this.id = generateId();
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.shift = shift;
    }

    public Doctor(String id, String name, Specialization specialization, int experience, Shift shift) {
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

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public Shift getShift() {
        return shift;
    }

    public void setShift(Shift shift) {
        this.shift = shift;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", specialization=" + specialization +
                ", experience=" + experience +
                ", shift=" + shift +
                '}';
    }
}
