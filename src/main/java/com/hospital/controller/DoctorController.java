package com.hospital.controller;

import com.hospital.entity.Patient;
import com.hospital.entity.User;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    public DoctorController(PatientRepository patientRepository, UserRepository userRepository) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
    }
    

    @GetMapping("/dashboard")
    public String doctorDashboard(Authentication auth, Model model) {
        User doctor = userRepository.findByUsername(auth.getName()).orElse(null);

        if (doctor == null && "doctor".equalsIgnoreCase(auth.getName())) {
            doctor = new User();
            doctor.setFullName("Dr. Shared Account");
            doctor.setRole("ROLE_DOCTOR");
        }

        model.addAttribute("user", doctor);        // <-- Now consistent with "user"
        model.addAttribute("doctorName", doctor != null ? doctor.getFullName() : "Doctor");

        // Today's patients (you can improve this later with proper filtering)
        List<Patient> patients = patientRepository.findAll();
        model.addAttribute("patients", patients);

        return "doctor/dashboard";   // Make sure your template is at src/main/resources/templates/doctor/dashboard.html
    }
}