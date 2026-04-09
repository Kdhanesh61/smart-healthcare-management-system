package com.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class EmergencyCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Doctor doctor;

    private LocalDateTime admissionTime;

    private boolean resolved = false;

    private String triageLevel;

    // 🔹 Default Constructor
    public EmergencyCase() {
    }

    // 🔹 Parameterized Constructor
    public EmergencyCase(Long id, Patient patient, Doctor doctor,
                         LocalDateTime admissionTime,
                         boolean resolved, String triageLevel) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.admissionTime = admissionTime;
        this.resolved = resolved;
        this.triageLevel = triageLevel;
    }

    // 🔹 Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public LocalDateTime getAdmissionTime() {
        return admissionTime;
    }

    public void setAdmissionTime(LocalDateTime admissionTime) {
        this.admissionTime = admissionTime;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }

    public String getTriageLevel() {
        return triageLevel;
    }

    public void setTriageLevel(String triageLevel) {
        this.triageLevel = triageLevel;
    }
}