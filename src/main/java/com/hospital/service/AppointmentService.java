package com.hospital.service;

import com.hospital.entity.Appointment;
import com.hospital.entity.Patient;
import com.hospital.enums.AppointmentStatus;
import com.hospital.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final NotificationService notificationService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              NotificationService notificationService) {
        this.appointmentRepository = appointmentRepository;
        this.notificationService = notificationService;
    }

    /**
     * Books a new appointment with proper validation and defaults
     */
    @Transactional
    public Appointment bookAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null");
        }

        // Set default status if not provided
        if (appointment.getStatus() == null) {
            appointment.setStatus(AppointmentStatus.CONFIRMED);
        }

        // Set appointment time if not provided (default to 1 hour from now)
        if (appointment.getAppointmentDate() == null) {
            appointment.setAppointmentDate(LocalDateTime.now().plusHours(1));
        }

        // Handle Patient - either use existing or create a walk-in patient
        if (appointment.getPatient() == null) {
            Patient walkInPatient = createWalkInPatient();
            appointment.setPatient(walkInPatient);
        } else if (appointment.getPatient().getPatientId() == null || 
                   appointment.getPatient().getPatientId().trim().isEmpty()) {
            // Generate patientId if missing
            String patientId = "P" + String.format("%04d", (int) (Math.random() * 9000) + 1000);
            appointment.getPatient().setPatientId(patientId);
        }

        // TODO: Add more validations (e.g., check doctor availability, past date, etc.)

        Appointment savedAppointment = appointmentRepository.save(appointment);

        // Send confirmation notification
        try {
            notificationService.sendAppointmentConfirmation(savedAppointment);
        } catch (Exception e) {
            // Log error but don't fail the booking
            System.err.println("Failed to send notification: " + e.getMessage());
        }

        return savedAppointment;
    }

    /**
     * Creates a default walk-in patient
     */
    private Patient createWalkInPatient() {
        Patient patient = new Patient();
        patient.setFullName("Walk-in Patient");   // Use fullName as per your Patient entity
        patient.setPhone("9999999999");           // Changed from mobileNumber (your entity uses 'phone')
        patient.setEmail("walkin@hospital.com");
        patient.setGender("Other");
        patient.setAddress("Hospital Walk-in");

        // Generate patientId
        String patientId = "P" + String.format("%04d", (int) (Math.random() * 9000) + 1000);
        patient.setPatientId(patientId);

        return patient;
    }

    /**
     * Find appointment by ID
     */
    public Appointment findById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
    }

    /**
     * Get all appointments
     */
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // You can add more methods here later, e.g.:
    // public List<Appointment> getAppointmentsByDoctor(Long doctorId) { ... }
    // public List<Appointment> getAppointmentsByPatient(Long patientId) { ... }
    // public void cancelAppointment(Long id) { ... }
}