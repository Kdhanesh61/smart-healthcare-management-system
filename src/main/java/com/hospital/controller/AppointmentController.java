package com.hospital.controller;

import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final PatientRepository patientRepository;

    public AppointmentController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Show Appointment Booking Form
    @GetMapping("/book")
    public String showBookForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "appointments/book";
    }

    // Save New Appointment
    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute Patient patient, Model model) {
        // Generate Patient ID
        String patientId = "PAT-" + (10000 + patientRepository.count());
        patient.setPatientId(patientId);
        patient.setRegistrationDate(LocalDate.now());

        patientRepository.save(patient);

        model.addAttribute("patientId", patientId);
        model.addAttribute("patientName", patient.getFullName());
        model.addAttribute("message", "Appointment booked successfully!");

        return "appointments/success";
    }

    // List All Patients/Appointments
    @GetMapping("/list")
    public String listAppointments(Model model) {
        model.addAttribute("patients", patientRepository.findAll());
        return "appointments/list";
    }
}