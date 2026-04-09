package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.LabTest;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {}
