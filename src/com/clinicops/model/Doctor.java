package com.clinicops.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private static int idCounter = 1;

    private final String id;
    private String name;
    private Specialization specialization;
    private int experience;
    private Shift shift;
    private final List<Slot> dailySlots;

    public Doctor(String name, Specialization specialization, int experience, Shift shift) {
        this.id = generateId();
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.shift = shift;
        this.dailySlots = generateDailySlots(shift);
    }

    public Doctor(String id, String name, Specialization specialization, int experience, Shift shift) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.shift = shift;
        this.dailySlots = generateDailySlots(shift);
    }

    private static synchronized String generateId() {
        return String.format("D%04d", idCounter++);
    }

    public static synchronized void updateIdCounter(int lastIdNum) {
        if (lastIdNum >= idCounter) {
            idCounter = lastIdNum + 1;
        }
    }

    private List<Slot> generateDailySlots(Shift shift) {
        List<Slot> slots = new ArrayList<>();
        
        if (shift == Shift.MORNING || shift == Shift.BOTH) {
            LocalTime start = LocalTime.of(9, 0);
            for (int i = 0; i < 8; i++) {
                slots.add(new Slot(start, start.plusMinutes(30)));
                start = start.plusMinutes(30);
            }
        }
        
        if (shift == Shift.EVENING || shift == Shift.BOTH) {
            LocalTime start = LocalTime.of(16, 0);
            for (int i = 0; i < 8; i++) {
                slots.add(new Slot(start, start.plusMinutes(30)));
                start = start.plusMinutes(30);
            }
        }
        return slots;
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
        // If shift changes, slots change, but we assume shift is final for this simple model
    }

    public List<Slot> getDailySlots() {
        return dailySlots;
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
