package com.hospital.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "medicine_dispenses")
public class MedicineDispense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @ManyToOne
    @JoinColumn(name = "medicine_id", nullable = false)
    private Medicine medicine;

    @Column(nullable = false)
    private Integer quantityIssued;

    @Column(nullable = false)
    private BigDecimal totalPrice;   // calculated price = unit price × quantity

    // Optional: date/time when dispensed
    private LocalDateTime dispensedAt = LocalDateTime.now();

    // Default constructor for JPA
    public MedicineDispense() {}

    // Business method used in your controller
    public void calculatePrice() {
        if (this.medicine != null && this.medicine.getUnitPrice() != null) {
            this.totalPrice = this.medicine.getUnitPrice()
                    .multiply(BigDecimal.valueOf(this.quantityIssued));
        } else {
            this.totalPrice = BigDecimal.ZERO;
        }
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Prescription getPrescription() { return prescription; }
    public void setPrescription(Prescription prescription) { this.prescription = prescription; }

    public Medicine getMedicine() { return medicine; }
    public void setMedicine(Medicine medicine) { this.medicine = medicine; }

    public Integer getQuantityIssued() { return quantityIssued; }
    public void setQuantityIssued(Integer quantityIssued) { this.quantityIssued = quantityIssued; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public LocalDateTime getDispensedAt() { return dispensedAt; }
    public void setDispensedAt(LocalDateTime dispensedAt) { this.dispensedAt = dispensedAt; }
}