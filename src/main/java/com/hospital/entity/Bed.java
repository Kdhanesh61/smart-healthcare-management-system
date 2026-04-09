package com.hospital.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "beds")
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ward_id")
    private Ward ward;

    private String bedNumber;
    private String status;

    // ────────────────────────────────────────────────
    // Changed to proper bidirectional mapping
    @OneToOne(mappedBy = "bed")          // ← inverse side
    private Admission currentAdmission;  // ← keep the field, but annotate it
    // ────────────────────────────────────────────────

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Ward getWard() { return ward; }
    public void setWard(Ward ward) { this.ward = ward; }

    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Admission getCurrentAdmission() {
        return currentAdmission;
    }

    public void setCurrentAdmission(Admission currentAdmission) {
        this.currentAdmission = currentAdmission;
    }
}