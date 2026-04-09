package com.hospital.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_issues")
public class InventoryIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private InventoryItem item;

    @Column(nullable = false)
    private Integer quantityIssued = 0;

    private LocalDateTime issuedAt;

    private String issuedTo;

    private String purpose;

    @Column(nullable = false)
    private BigDecimal totalCost = BigDecimal.ZERO;

    // Constructors
    public InventoryIssue() {
    }

    // ───────────────────────────────────────────────
    // Business logic
    // ───────────────────────────────────────────────
    public BigDecimal calculateCost() {
        if (item == null || item.getUnitPrice() == null || quantityIssued == null || quantityIssued <= 0) {
            return BigDecimal.ZERO;
        }
        return item.getUnitPrice().multiply(BigDecimal.valueOf(quantityIssued));
    }

    public void updateTotalCost() {
        this.totalCost = calculateCost();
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

    public InventoryItem getItem() {
        return item;
    }

    public void setItem(InventoryItem item) {
        this.item = item;
        updateTotalCost(); // auto-update cost when item changes
    }

    public Integer getQuantityIssued() {
        return quantityIssued;
    }

    public void setQuantityIssued(Integer quantityIssued) {
        this.quantityIssued = quantityIssued != null ? quantityIssued : 0;
        updateTotalCost(); // auto-update cost when quantity changes
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void setIssuedTo(String issuedTo) {
        this.issuedTo = issuedTo;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost != null ? totalCost : BigDecimal.ZERO;
    }
}