package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.InventoryIssue;

public interface InventoryIssueRepository extends JpaRepository<InventoryIssue, Long> {}