package com.hospital.controller;

import com.hospital.entity.*;
import com.hospital.enums.AdmissionStatus;
import com.hospital.repository.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final BillRepository billRepository;
    private final AdmissionRepository admissionRepository;
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final MedicineRepository medicineRepository;
    private final WardRepository wardRepository;

    public AdminController(
            BillRepository billRepository,
            AdmissionRepository admissionRepository,
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            MedicineRepository medicineRepository,
            WardRepository wardRepository) {
        this.billRepository = billRepository;
        this.admissionRepository = admissionRepository;
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.medicineRepository = medicineRepository;
        this.wardRepository = wardRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam(value = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate filterDate,
            Model model) {

        LocalDate today = (filterDate != null) ? filterDate : LocalDate.now();
        LocalDate monthStart = today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate monthEnd = today.with(TemporalAdjusters.lastDayOfMonth());

        // Fetch data once
        List<Bill> bills = billRepository.findAll();
        List<Ward> wards = wardRepository.findAll();
        List<Medicine> lowStockMedicines = medicineRepository.findByCurrentStockLessThan(50);

        // ───────────────────────────────────────────────
        // Financial calculations - use BigDecimal everywhere
        // ───────────────────────────────────────────────
        BigDecimal totalRevenue = bills.stream()
                .map(Bill::getPaidAmount)
                .filter(amount -> amount != null && amount.compareTo(BigDecimal.ZERO) > 0)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalBilled = bills.stream()
                .map(Bill::getTotalAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal pendingTotal = bills.stream()
                .map(Bill::getPendingAmount)
                .filter(amount -> amount != null && amount.compareTo(BigDecimal.ZERO) > 0)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long unpaidBillsCount = bills.stream()
                .filter(b -> b.getPendingAmount() != null && b.getPendingAmount().compareTo(BigDecimal.ZERO) > 0)
                .count();

        // ───────────────────────────────────────────────
        // Patient & appointment stats
        // ───────────────────────────────────────────────
        long todayAppointments = appointmentRepository.findAll().stream()
                .filter(a -> a.getAppointmentTime() != null && a.getAppointmentTime().toLocalDate().equals(today))
                .count();

        long activeAdmissions = admissionRepository.findByStatus(AdmissionStatus.ACTIVE).size();

     // Bed occupancy
        int totalBeds = wards.stream()
            .filter(w -> w.getTotalBeds() != null)
            .mapToInt(Ward::getTotalBeds)
            .sum();

        int availableBedsSum = wards.stream()
            .filter(w -> w.getAvailableBeds() != null)
            .mapToInt(Ward::getAvailableBeds)
            .sum();

        long occupiedBeds = totalBeds - availableBedsSum;

        double occupancyPercent = totalBeds > 0 ? (occupiedBeds * 100.0 / totalBeds) : 0.0;
        // ───────────────────────────────────────────────
        // Pass everything to Thymeleaf
        // ───────────────────────────────────────────────
        model.addAttribute("today", today);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("pendingTotal", pendingTotal);          // now fixed
        model.addAttribute("totalBilled", totalBilled);
        model.addAttribute("unpaidBillsCount", unpaidBillsCount);
        model.addAttribute("todayAppointments", todayAppointments);
        model.addAttribute("activeAdmissions", activeAdmissions);
        model.addAttribute("occupancyPercent", String.format("%.1f", occupancyPercent));
        model.addAttribute("totalBeds", totalBeds);
        model.addAttribute("occupiedBeds", occupiedBeds);
        model.addAttribute("lowStockCount", lowStockMedicines.size());
        model.addAttribute("lowStockItems", lowStockMedicines);

        return "admin/dashboard";
    }

    // Pending bills page
    @GetMapping("/bills/pending")
    public String pendingBills(Model model) {
        List<Bill> pending = billRepository.findAll().stream()
                .filter(b -> b.getPendingAmount() != null && b.getPendingAmount().compareTo(BigDecimal.ZERO) > 0)
                .collect(Collectors.toList());
        model.addAttribute("bills", pending);
        model.addAttribute("title", "Pending & Partially Paid Bills");
        return "billing/list";
    }

    // Active inpatients
    @GetMapping("/inpatients")
    public String activeInpatients(Model model) {
        List<Admission> active = admissionRepository.findByStatus(AdmissionStatus.ACTIVE);
        model.addAttribute("admissions", active);
        model.addAttribute("title", "Current Inpatients");
        return "ipd/active-list";
    }

    // Quick links page
    @GetMapping("/quick-links")
    public String quickLinks() {
        return "admin/quick-links";
    }
}