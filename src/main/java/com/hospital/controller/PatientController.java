package com.hospital.controller;

import com.hospital.entity.Patient;
import com.hospital.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    // Show Patient List
    @GetMapping
    public String listPatients(Model model) {
        model.addAttribute("title", "HMS - Patients");
        model.addAttribute("content", "patients/list");
        model.addAttribute("patients", patientService.getAllPatients());
        return "layout";
    }

    // Show Add Patient Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("title", "HMS - Add Patient");
        model.addAttribute("content", "patients/add");
        model.addAttribute("patient", new Patient());   // Empty object for form binding
        return "layout";
    }

    // Save Patient
    @PostMapping("/add")
    public String savePatient(@ModelAttribute Patient patient, Model model) {
        patientService.savePatient(patient);
        return "redirect:/patients";   // Redirect to list after saving
    }
}