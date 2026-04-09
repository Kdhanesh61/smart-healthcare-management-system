package com.hospital.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "wards")
public class Ward {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String type;  // e.g. "General", "ICU", "Pediatric", etc.

    @Column(nullable = false)
    private Integer totalBeds;

    @Column(nullable = false)
    private Integer availableBeds;

    // Constructors
    public Ward() {
    }

    public Ward(String name, String type, Integer totalBeds, Integer availableBeds) {
        this.name = name;
        this.type = type;
        this.totalBeds = totalBeds != null ? totalBeds : 0;
        this.availableBeds = availableBeds != null ? availableBeds : 0;
    }

    // Getters & Setters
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getTotalBeds() {
        return totalBeds;
    }

    public void setTotalBeds(Integer totalBeds) {
        this.totalBeds = totalBeds != null ? totalBeds : 0;
    }

    public Integer getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(Integer availableBeds) {
        this.availableBeds = availableBeds != null ? availableBeds : 0;
    }

    // Helper method for occupancy percentage (optional but useful)
    public double getOccupancyPercent() {
        if (totalBeds == null || totalBeds == 0) {
            return 0.0;
        }
        int occupied = totalBeds - availableBeds;
        return (occupied * 100.0) / totalBeds;
    }

    @Override
    public String toString() {
        return "Ward{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", totalBeds=" + totalBeds +
                ", availableBeds=" + availableBeds +
                '}';
    }
}