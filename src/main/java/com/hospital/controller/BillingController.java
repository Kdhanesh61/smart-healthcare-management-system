package com.hospital.controller;

import com.hospital.entity.*;
import com.hospital.enums.AppointmentStatus;
import com.hospital.enums.BillStatus;
import com.hospital.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/billing")
public class BillingController {

    private final BillRepository billRepo;
    private final PaymentRepository paymentRepo;
    private final AppointmentRepository appointmentRepo;
    private final PrescriptionRepository prescriptionRepo;

    public BillingController(BillRepository billRepo,
                             PaymentRepository paymentRepo,
                             AppointmentRepository appointmentRepo,
                             PrescriptionRepository prescriptionRepo) {
        this.billRepo = billRepo;
        this.paymentRepo = paymentRepo;
        this.appointmentRepo = appointmentRepo;
        this.prescriptionRepo = prescriptionRepo;
    }

    @GetMapping("/my-bills")
    public String myBills(Model model) {
        model.addAttribute("bills", List.of()); // TODO: Add real patient logic later
        return "billing/my-bills";
    }

    @GetMapping("/all")
    public String allBills(Model model) {
        List<Bill> pendingBills = billRepo.findByStatus(BillStatus.PENDING);
        model.addAttribute("bills", pendingBills);
        return "billing/all-bills";
    }

    @PostMapping("/generate/{appointmentId}")
    public String generateBill(@PathVariable Long appointmentId, Model model) {
        Appointment appt = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        // Fixed: Compare enum properly (was causing "incompatible operand types String and AppointmentStatus")
        if (appt.getStatus() != AppointmentStatus.PRESCRIBED) {
            model.addAttribute("error", "Appointment is not yet prescribed by doctor");
            return "redirect:/doctor/dashboard";
        }

        // Fixed: Now existsByAppointmentId exists in repository
        if (billRepo.existsByAppointmentId(appointmentId)) {
            Long existingBillId = billRepo.findByAppointmentId(appointmentId).get(0).getId();
            return "redirect:/billing/view/" + existingBillId;
        }

        Bill bill = new Bill();
        bill.setAppointment(appt);
        bill.setStatus(BillStatus.PENDING);
        bill.setPaidAmount(BigDecimal.ZERO);

        // Consultation Fee
        BillItem consultation = new BillItem();
        consultation.setBill(bill);
        consultation.setDescription("Consultation Fee - Dr. " +
                (appt.getDoctor() != null ? appt.getDoctor().getFullName() : "Doctor"));
        consultation.setUnitPrice(BigDecimal.valueOf(500));
        consultation.setQuantity(1);
        consultation.calculateAmount();
        bill.getItems().add(consultation);

        // Medicine Charges from Prescription
        List<Prescription> prescriptions = prescriptionRepo.findByAppointmentId(appointmentId);
        if (!prescriptions.isEmpty()) {
            BillItem medicineItem = new BillItem();
            medicineItem.setBill(bill);
            medicineItem.setDescription("Medicines from Prescription");
            medicineItem.setUnitPrice(BigDecimal.valueOf(800)); // TODO: Calculate real total later
            medicineItem.setQuantity(1);
            medicineItem.calculateAmount();
            bill.getItems().add(medicineItem);
        }

        bill.calculateTotal();
        billRepo.save(bill);

        return "redirect:/billing/view/" + bill.getId();
    }

    @GetMapping("/view/{id}")
    public String viewBill(@PathVariable Long id, Model model) {
        Bill bill = billRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        model.addAttribute("bill", bill);
        model.addAttribute("payments", paymentRepo.findByBillId(id));
        return "billing/view";
    }

    @PostMapping("/pay/{billId}")
    public String makePayment(@PathVariable Long billId,
                              @RequestParam BigDecimal amount,
                              @RequestParam String method) {

        Bill bill = billRepo.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        Payment payment = new Payment();
        payment.setBill(bill);
        payment.setAmount(amount);
        payment.setPaymentMethod(method);
        paymentRepo.save(payment);

        bill.setPaidAmount(bill.getPaidAmount().add(amount));
        if (bill.getPaidAmount().compareTo(bill.getTotalAmount()) >= 0) {
            bill.setStatus(BillStatus.PAID);
        }
        billRepo.save(bill);

        return "redirect:/billing/view/" + billId;
    }
}