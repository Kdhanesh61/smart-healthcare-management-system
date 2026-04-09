package com.hospital.controller;

import com.hospital.entity.Appointment;
import com.hospital.service.AppointmentService;
import com.hospital.service.NotificationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private final AppointmentService appointmentService;
    private final NotificationService notificationService;

    public StaffController(AppointmentService appointmentService, NotificationService notificationService) {
        this.appointmentService = appointmentService;
        this.notificationService = notificationService;
    }

    // Show Staff Dashboard
    @GetMapping("/dashboard")
    public String staffDashboard(Model model) {
        model.addAttribute("title", "Staff Dashboard");
        model.addAttribute("content", "staff/dashboard");
        model.addAttribute("currentPage", "staff");
        return "layout";
    }

    // Book Appointment
    @GetMapping("/book-appointment")
    public String showBookAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "staff/book-appointment";
    }

    @PostMapping("/book-appointment")
    public String bookAppointment(@ModelAttribute Appointment appointment, Model model) {
        Appointment saved = appointmentService.bookAppointment(appointment);
        
        model.addAttribute("message", "Appointment booked successfully! SMS sent to patient.");
        return "redirect:/staff/dashboard";
    }
}