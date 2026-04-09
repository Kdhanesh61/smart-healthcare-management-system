package com.hospital.service;

import com.hospital.entity.Appointment;
import com.hospital.entity.Patient;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    // ==================== SMS Simulation ====================
    public void sendSms(String mobile, String message) {
        if (mobile == null || mobile.trim().isEmpty()) {
            System.out.println("⚠️ [SMS] Skipped: No mobile number provided");
            return;
        }
        System.out.println("📱 [SMS Sent] To: " + mobile + " | Message: " + message);
        // TODO: Integrate with real SMS gateway (MSG91, Fast2SMS, Twilio, etc.)
    }

    // ==================== 1. Appointment Confirmation ====================
    public void sendAppointmentConfirmation(Appointment appointment) {
        if (appointment == null || appointment.getPatient() == null) {
            System.out.println("⚠️ Cannot send appointment confirmation: Appointment or Patient is null");
            return;
        }

        Patient patient = appointment.getPatient();

        String patientName = patient.getFullName() != null ? patient.getFullName() : "Patient";
        String patientId = patient.getPatientId() != null ? patient.getPatientId() : "N/A";
        String mobile = patient.getPhone();                    // Fixed: Use 'phone' instead of 'mobileNumber'

        String appointmentTime = appointment.getAppointmentDate() != null 
                ? appointment.getAppointmentDate().toLocalTime().toString() 
                : "N/A";

        String message = String.format(
            "Dear %s (Patient ID: %s),\nYour appointment has been confirmed.\nTime: %s\nThank you for choosing our hospital.",
            patientName, patientId, appointmentTime
        );

        sendSms(mobile, message);
    }

    // ==================== 2. Notify Doctor ====================
    public void notifyDoctor(String doctorUsername, String patientName) {
        if (doctorUsername == null) {
            System.out.println("⚠️ Cannot notify doctor: Username is null");
            return;
        }
        System.out.println("👨‍⚕️ [Doctor Notification] Dr. " + doctorUsername +
                " → Patient '" + patientName + "' is ready for consultation.");
    }

    // ==================== 3. Notify Lab Technician ====================
    public void notifyLabTechnician(String labTechUsername, String testType, String patientName) {
        if (labTechUsername == null) {
            System.out.println("⚠️ Cannot notify lab technician: Username is null");
            return;
        }
        System.out.println("🧪 [Lab Request] To Lab Tech '" + labTechUsername +
                "' | Test: " + testType + " | Patient: " + patientName);
    }

    // ==================== 4. Notify Doctor - Lab Report Ready ====================
    public void notifyDoctorReportReady(String doctorUsername, String patientName) {
        if (doctorUsername == null) {
            System.out.println("⚠️ Cannot notify doctor about report: Username is null");
            return;
        }
        System.out.println("📄 [Lab Report Ready] For Doctor '" + doctorUsername +
                "' | Patient: " + patientName);
    }

    // ==================== 5. Notify Pharmacy ====================
    public void notifyPharmacy(String pharmacistUsername, String patientName) {
        if (pharmacistUsername == null) {
            System.out.println("⚠️ Cannot notify pharmacy: Username is null");
            return;
        }
        System.out.println("💊 [Prescription Sent] To Pharmacist '" + pharmacistUsername +
                "' | Patient: " + patientName);
    }

    // ==================== 6. Notify Patient - Medicine Ready ====================
    public void notifyPatientMedicineReady(String mobile, String patientName) {
        if (mobile == null || mobile.trim().isEmpty()) {
            System.out.println("⚠️ Cannot send medicine ready notification: No mobile number");
            return;
        }

        String message = String.format(
            "Dear %s,\nYour prescribed medicines are now ready at the Pharmacy.\nPlease collect them at your earliest convenience.\nThank you!",
            patientName
        );

        sendSms(mobile, message);
    }

    // ==================== Bonus: General Notification Method ====================
    /**
     * Generic method to send custom notification (useful for future extensions)
     */
    public void sendCustomNotification(String mobile, String subject, String messageBody) {
        String fullMessage = "[" + subject + "] " + messageBody;
        sendSms(mobile, fullMessage);
    }
}