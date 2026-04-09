package com.hospital.service.impl;

import com.hospital.entity.Doctor;
import com.hospital.entity.Prescription;
import com.hospital.entity.TestRequest;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PrescriptionRepository;
import com.hospital.repository.TestRequestRepository;
import com.hospital.service.DoctorService;
import com.hospital.service.NotificationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final TestRequestRepository testRequestRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final NotificationService notificationService;

    public DoctorServiceImpl(DoctorRepository doctorRepository,
                             TestRequestRepository testRequestRepository,
                             PrescriptionRepository prescriptionRepository,
                             NotificationService notificationService) {
        this.doctorRepository = doctorRepository;
        this.testRequestRepository = testRequestRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.notificationService = notificationService;
    }

    // ====================== Basic Doctor CRUD ======================
    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor getDoctorById(Long id) {
        Optional<Doctor> doctor = doctorRepository.findById(id);
        return doctor.orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
    }

    @Override
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor existingDoctor = getDoctorById(id);

        // Fixed: Use firstName and lastName instead of name
        existingDoctor.setFirstName(updatedDoctor.getFirstName());
        existingDoctor.setLastName(updatedDoctor.getLastName());
        existingDoctor.setSpecialization(updatedDoctor.getSpecialization());
        existingDoctor.setEmail(updatedDoctor.getEmail());
        existingDoctor.setPhone(updatedDoctor.getPhone());
        existingDoctor.setLicenseNumber(updatedDoctor.getLicenseNumber());

        return doctorRepository.save(existingDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    // ====================== Doctor Specific Functions ======================
    @Override
    public TestRequest requestTest(Long appointmentId, String testType, String doctorUsername) {
        TestRequest testRequest = new TestRequest();

        testRequest.setTestType(testType);
        testRequest.setRequestedAt(LocalDateTime.now());
        testRequest.setStatus("PENDING");

        TestRequest saved = testRequestRepository.save(testRequest);

        notificationService.notifyLabTechnician("labtech", testType, "Patient Name");

        return saved;
    }

    @Override
    public Prescription issuePrescription(Long appointmentId, String medicines, String instructions) {
        Prescription prescription = new Prescription();

        prescription.setMedicines(medicines);
        prescription.setInstructions(instructions);
        prescription.setIssuedAt(LocalDateTime.now());
        prescription.setStatus("PENDING");

        Prescription saved = prescriptionRepository.save(prescription);

        notificationService.notifyPharmacy("pharmacist", "Patient Name");

        return saved;
    }
}