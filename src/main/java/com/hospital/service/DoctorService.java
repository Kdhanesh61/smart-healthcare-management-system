package com.hospital.service;

import com.hospital.entity.Doctor;
import com.hospital.entity.Prescription;
import com.hospital.entity.TestRequest;
import java.util.List;

public interface DoctorService {

    // Basic Doctor CRUD
    List<Doctor> getAllDoctors();
    Doctor saveDoctor(Doctor doctor);
    Doctor getDoctorById(Long id);
    Doctor updateDoctor(Long id, Doctor doctor);
    void deleteDoctor(Long id);

    // Doctor Specific Functions
    TestRequest requestTest(Long appointmentId, String testType, String doctorUsername);
    Prescription issuePrescription(Long appointmentId, String medicines, String instructions);
}