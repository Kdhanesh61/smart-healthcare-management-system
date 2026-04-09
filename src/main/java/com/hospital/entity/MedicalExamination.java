package com.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class MedicalExamination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symptoms;
    private String diagnosis;
    private String notes;

    // ✅ IMPORTANT FIELD
    private LocalDateTime examinedAt;

    @OneToOne
    private Appointment appointment;

    // Getters & Setters
    public Long getId() { return id; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getExaminedAt() { return examinedAt; }
    public void setExaminedAt(LocalDateTime examinedAt) { this.examinedAt = examinedAt; }

    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }
}