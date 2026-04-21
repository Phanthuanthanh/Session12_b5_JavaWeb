package com.example.b5.model;

import java.time.LocalDate;

public class Doctor {

    private String doctorId;
    private String name;
    private String specialty;
    private Integer yearsExperience;
    private String phoneNumber;
    private String address;
    private LocalDate joinDate;
    private String avatarFileName;

    public Doctor() {
    }

    public Doctor(String doctorId, String name, String specialty, Integer yearsExperience,
                  String phoneNumber, String address, LocalDate joinDate, String avatarFileName) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
        this.yearsExperience = yearsExperience;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.joinDate = joinDate;
        this.avatarFileName = avatarFileName;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public Integer getYearsExperience() {
        return yearsExperience;
    }

    public void setYearsExperience(Integer yearsExperience) {
        this.yearsExperience = yearsExperience;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public String getAvatarFileName() {
        return avatarFileName;
    }

    public void setAvatarFileName(String avatarFileName) {
        this.avatarFileName = avatarFileName;
    }
}

