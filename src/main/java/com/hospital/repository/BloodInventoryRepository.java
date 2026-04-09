package com.hospital.repository;

import com.hospital.entity.BloodInventory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BloodInventoryRepository extends JpaRepository<BloodInventory, Long> {
    // you can add custom queries later if needed

    // ✅ match entity field names exactly
    List<BloodInventory> findByBloodTypeAndQuantityUnitsGreaterThan(
            String bloodType, int quantityUnits);
}