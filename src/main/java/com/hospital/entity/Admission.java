package com.hospital.entity;

import com.hospital.enums.AdmissionStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "admissions")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "bed_id")
    private Bed bed;
    private LocalDate admissionDate = LocalDate.now();
    private LocalDate dischargeDate;

    private String reason;
    private String diagnosisOnAdmission;

    @Enumerated(EnumType.STRING)
    private AdmissionStatus status = AdmissionStatus.ACTIVE;

    // Use wrapper type so it can be null
    private Double dailyCharge;

    // Constructors (optional but useful)
    public Admission() {}

    // Getters & Setters – fixed and consistent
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

    public Bed getBed() {
        return bed;
    }

    public void setBed(Bed bed) {
        this.bed = bed;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public LocalDate getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(LocalDate dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getDiagnosisOnAdmission() {
        return diagnosisOnAdmission;
    }

    public void setDiagnosisOnAdmission(String diagnosisOnAdmission) {
        this.diagnosisOnAdmission = diagnosisOnAdmission;
    }

    public AdmissionStatus getStatus() {
        return status;
    }

    public void setStatus(AdmissionStatus status) {
        this.status = status;
    }

    // Correct getter – returns Double (wrapper)
    public Double getDailyCharge() {
        return dailyCharge;
    }

    // Setter – accepts Double (can be null)
    public void setDailyCharge(Double dailyCharge) {
        this.dailyCharge = dailyCharge;
    }

    // Optional: convenience method if you prefer primitive in some places
    public double getDailyChargeOrDefault(double defaultValue) {
        return dailyCharge != null ? dailyCharge : defaultValue;
    }
}