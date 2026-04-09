package com.hospital.repository;

import com.hospital.entity.MedicineDispense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineDispenseRepository extends JpaRepository<MedicineDispense, Long> {
    // Add custom queries later if needed, e.g.:
    // List<MedicineDispense> findByPrescriptionId(Long prescriptionId);
}