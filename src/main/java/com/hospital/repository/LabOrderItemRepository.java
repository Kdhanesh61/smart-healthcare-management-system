package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.LabOrderItem;

public interface LabOrderItemRepository extends JpaRepository<LabOrderItem, Long> {}