package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.Ward;

public interface WardRepository extends JpaRepository<Ward, Long> {}