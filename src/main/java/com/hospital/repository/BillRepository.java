package com.hospital.repository;

import com.hospital.entity.Bill;
import com.hospital.enums.BillStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findByAppointmentId(Long appointmentId);     // Used in generateBill()

    boolean existsByAppointmentId(Long appointmentId);      // Fixed: Now added

    List<Bill> findByStatus(BillStatus status);             // Already used in allBills()
}