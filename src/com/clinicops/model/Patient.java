package com.clinicops.model;

public class Patient {
    private static int idCounter = 1;

    private final String id;
    private String name;
    private String gender;
    private int age;
    private String mobileNumber;

    public Patient(String name, String gender, int age, String mobileNumber) {
        this.id = generateId();
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.mobileNumber = mobileNumber;
    }

    public Patient(String id, String name, String gender, int age, String mobileNumber) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.mobileNumber = mobileNumber;
    }

    private static synchronized String generateId() {
        return String.format("P%04d", idCounter++);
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }
}
