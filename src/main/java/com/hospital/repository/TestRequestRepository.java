package com.hospital.repository;

import com.hospital.entity.TestRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRequestRepository extends JpaRepository<TestRequest, Long> {
}