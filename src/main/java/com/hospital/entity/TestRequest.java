package com.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TestRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Appointment appointment;

    @ManyToOne
    private User doctor;

    @ManyToOne
    private User labTechnician;

    private String testType;
    private String description;
    private LocalDateTime requestedAt;
    private LocalDateTime completedAt;
    private String labReport;
    private String status = "PENDING";

    // ==================== Getters and Setters ====================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }

    public User getDoctor() { return doctor; }
    public void setDoctor(User doctor) { this.doctor = doctor; }

    public User getLabTechnician() { return labTechnician; }
    public void setLabTechnician(User labTechnician) { this.labTechnician = labTechnician; }

    public String getTestType() { return testType; }
    public void setTestType(String testType) { this.testType = testType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public String getLabReport() { return labReport; }
    public void setLabReport(String labReport) { this.labReport = labReport; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}