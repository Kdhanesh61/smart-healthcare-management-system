package com.hospital.config;

import com.hospital.entity.User;
import com.hospital.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void initDefaultUsers() {
        System.out.println("🔄 Initializing default users...");

        // ====================== ADMIN (Full Access) ======================
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFullName("Hospital Administrator");
            admin.setEmail("admin@hospital.com");
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
            System.out.println("✅ Admin created → username: admin | password: admin123");
        }

        // ====================== STAFF (Limited Access) ======================
        if (userRepository.findByUsername("staff").isEmpty()) {
            User staff = new User();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("staff123"));
            staff.setFullName("Hospital Staff");
            staff.setEmail("staff@hospital.com");
            staff.setRole("ROLE_STAFF");
            userRepository.save(staff);
            System.out.println("✅ Staff created → username: staff | password: staff123");
        }

        // ====================== DOCTOR ======================
        if (userRepository.findByUsername("doctor").isEmpty()) {
            User doctor = new User();
            doctor.setUsername("doctor");
            doctor.setPassword(passwordEncoder.encode("doctor123"));
            doctor.setFullName("Dr. John Doe");
            doctor.setEmail("doctor@hospital.com");
            doctor.setRole("ROLE_DOCTOR");
            userRepository.save(doctor);
            System.out.println("✅ Doctor created → username: doctor | password: doctor123");
        }

        // ====================== LAB TECHNICIAN ======================
        if (userRepository.findByUsername("labtech").isEmpty()) {
            User labTech = new User();
            labTech.setUsername("labtech");
            labTech.setPassword(passwordEncoder.encode("lab123"));
            labTech.setFullName("Lab Technician");
            labTech.setEmail("labtech@hospital.com");
            labTech.setRole("ROLE_LAB_TECHNICIAN");
            userRepository.save(labTech);
            System.out.println("✅ Lab Technician created → username: labtech | password: lab123");
        }

        // ====================== PHARMACIST ======================
        if (userRepository.findByUsername("pharmacist").isEmpty()) {
            User pharmacist = new User();
            pharmacist.setUsername("pharmacist");
            pharmacist.setPassword(passwordEncoder.encode("pharma123"));
            pharmacist.setFullName("Pharmacist");
            pharmacist.setEmail("pharmacist@hospital.com");
            pharmacist.setRole("ROLE_PHARMACY");
            userRepository.save(pharmacist);
            System.out.println("✅ Pharmacist created → username: pharmacist | password: pharma123");
        }

        System.out.println("✅ All default users initialized successfully!");
    }
}