package com.hospital.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.Bill;

public interface BillItemRepository extends JpaRepository<Bill, Long> {
}
