package com.hospital.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    @Column(nullable = false)
    private BigDecimal price = BigDecimal.ZERO;  // This is the unit price per item

    @Column(nullable = false)
    private Integer currentStock = 0;  // ← Added: stock quantity

    // Constructors
    public Medicine() {
    }

    public Medicine(String name, String description, BigDecimal price, Integer currentStock) {
        this.name = name;
        this.description = description;
        this.price = price != null ? price : BigDecimal.ZERO;
        this.currentStock = currentStock != null ? currentStock : 0;
    }

    // ───────────────────────────────────────────────
    // Getters & Setters (all important ones)
    // ───────────────────────────────────────────────
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // VERY IMPORTANT: These two methods were missing
    public BigDecimal getUnitPrice() {
        return price;  // or rename field to unitPrice if you prefer
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.price = unitPrice != null ? unitPrice : BigDecimal.ZERO;
    }

    public Integer getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(Integer currentStock) {
        this.currentStock = currentStock != null ? currentStock : 0;
    }

    // Optional helper: reduce stock when dispensing
    public void reduceStock(int quantity) {
        if (quantity > currentStock) {
            throw new IllegalArgumentException("Not enough stock for " + name);
        }
        this.currentStock -= quantity;
    }

    @Override
    public String toString() {
        return "Medicine{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", currentStock=" + currentStock +
                '}';
    }
}