package com.hospital.repository;

import com.hospital.entity.MedicalExamination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MedicalExaminationRepository extends JpaRepository<MedicalExamination, Long> {

    List<MedicalExamination> findByExaminedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}