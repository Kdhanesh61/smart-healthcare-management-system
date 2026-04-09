package com.hospital.entity;

import jakarta.persistence.*;
import com.hospital.enums.LabOrderStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lab_orders")
public class LabOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false)
    private LocalDateTime orderedAt;

    private LocalDateTime collectedAt;

    private LocalDateTime reportedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LabOrderStatus status;

    @OneToMany(mappedBy = "labOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LabOrderItem> items = new ArrayList<>();

    // ───────────────────────────────────────────────
    // Constructors
    // ───────────────────────────────────────────────
    public LabOrder() {
        this.orderedAt = LocalDateTime.now();
        this.status = LabOrderStatus.ORDERED;  // default status
    }

    // ───────────────────────────────────────────────
    // Getters & Setters
    // ───────────────────────────────────────────────
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public LocalDateTime getOrderedAt() {
        return orderedAt;
    }

    public void setOrderedAt(LocalDateTime orderedAt) {
        this.orderedAt = orderedAt;
    }

    public LocalDateTime getCollectedAt() {
        return collectedAt;
    }

    public void setCollectedAt(LocalDateTime collectedAt) {
        this.collectedAt = collectedAt;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(LocalDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }

    public LabOrderStatus getStatus() {
        return status;
    }

    public void setStatus(LabOrderStatus status) {
        this.status = status;
    }

    public List<LabOrderItem> getItems() {
        return items;
    }

    public void setItems(List<LabOrderItem> items) {
        this.items = items != null ? items : new ArrayList<>();
    }

    // ───────────────────────────────────────────────
    // Helper methods
    // ───────────────────────────────────────────────
    public void addItem(LabOrderItem item) {
        if (item != null) {
            items.add(item);
            item.setLabOrder(this);
        }
    }

    public void removeItem(LabOrderItem item) {
        if (items.remove(item)) {
            item.setLabOrder(null);
        }
    }

    @Override
    public String toString() {
        return "LabOrder{" +
                "id=" + id +
                ", appointmentId=" + (appointment != null ? appointment.getId() : null) +
                ", patientId=" + (patient != null ? patient.getId() : null) +
                ", status=" + status +
                ", orderedAt=" + orderedAt +
                ", itemsCount=" + items.size() +
                '}';
    }
}