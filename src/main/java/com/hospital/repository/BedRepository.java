package com.hospital.repository;

import com.hospital.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BedRepository extends JpaRepository<Bed, Long> {

    // This method is already used in your controller → must be here
    List<Bed> findByStatus(String status);

    // You can add more custom queries later, e.g.:
    // Optional<Bed> findByBedNumber(String bedNumber);
    // List<Bed> findByWardId(Long wardId);
}