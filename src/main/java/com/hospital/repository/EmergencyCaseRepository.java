package com.hospital.repository;

import com.hospital.entity.EmergencyCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EmergencyCaseRepository extends JpaRepository<EmergencyCase, Long> {

    // ✅ correct (uses relationship field)
    List<EmergencyCase> findByPatient_Id(Long patientId);

    List<EmergencyCase> findByDoctor_Id(Long doctorId);

    List<EmergencyCase> findByAdmissionTimeBetween(LocalDateTime start, LocalDateTime end);

    List<EmergencyCase> findByResolvedFalseOrderByAdmissionTimeDesc();

    List<EmergencyCase> findByTriageLevel(String triageLevel);
    
    
}