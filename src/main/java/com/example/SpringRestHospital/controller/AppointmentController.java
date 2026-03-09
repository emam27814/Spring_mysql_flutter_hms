package com.example.SpringRestHospital.controller;

import com.example.SpringRestHospital.entity.Appointment;
import com.example.SpringRestHospital.entity.Patient;
import com.example.SpringRestHospital.entity.User;
import com.example.SpringRestHospital.enums.AppointmentStatus;
import com.example.SpringRestHospital.services.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@Tag(name = "Appointment", description = "Appointment management")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final com.example.SpringRestHospital.repository.PatientRepository patientRepository;
    private final com.example.SpringRestHospital.repository.DoctorRepository doctorRepository;
    private final com.example.SpringRestHospital.repository.UserRepository userRepository;

    public AppointmentController(AppointmentService appointmentService,
            com.example.SpringRestHospital.repository.PatientRepository patientRepository,
            com.example.SpringRestHospital.repository.DoctorRepository doctorRepository,
            com.example.SpringRestHospital.repository.UserRepository userRepository) {
        this.appointmentService = appointmentService;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    /**
     * Helper to resolve a Patient profile from a User, 
     * auto-creating the record if missing (Auto-Healing).
     */
    private Patient resolvePatient(User user) {
        return patientRepository.findByEmail(user.getEmail()).orElseGet(() -> {
            System.out.println("DEBUG: Auto-healing: Creating missing patient profile for " + user.getEmail());
            Patient newPatient = new Patient();
            newPatient.setFullName(user.getFullName());
            newPatient.setEmail(user.getEmail());
            newPatient.setPhone(user.getPhone());
            newPatient.setRegistrationDate(new Date());
            return patientRepository.save(newPatient);
        });
    }

    // LIST DOCTORS (For Dropdown)
    @GetMapping("/doctors")
    public ResponseEntity<List<com.example.SpringRestHospital.entity.Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorRepository.findAll());
    }

    // Patient books appointment (Automatic Patient Resolution)
    @PostMapping
    @Operation(summary = "Patient books an appointment")
    public ResponseEntity<?> create(@RequestBody Appointment appointment) {
        System.out.println("DEBUG: Entering create");
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getName().equals("anonymousUser")) {
             System.out.println("DEBUG: Not authenticated");
             return ResponseEntity.status(401).body("Authentication required");
        }

        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return ResponseEntity.status(404).body("User record not found");

        // Resolve or Auto-Create Patient
        Patient patient = resolvePatient(user);
        appointment.setPatient(patient);
        appointment.setStatus(AppointmentStatus.PENDING);

        if (appointment.getDoctor() == null || appointment.getDoctor().getId() == null) {
            return ResponseEntity.badRequest().body("Doctor is required");
        }
        
        return ResponseEntity.ok(appointmentService.createAppointment(appointment));
    }

    // LOGGED-IN DOCTOR Appointments
    @GetMapping("/doctor/my-appointments")
    public ResponseEntity<?> myDoctorAppointments() {
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getName().equals("anonymousUser")) {
            return ResponseEntity.status(401).body("Authentication required");
        }

        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return ResponseEntity.status(404).body("User not found");

        com.example.SpringRestHospital.entity.Doctor doctor = doctorRepository.findByEmail(user.getEmail())
                .orElse(null);
        if (doctor == null) return ResponseEntity.status(404).body("Doctor profile not found");

        return ResponseEntity.ok(appointmentService.getDoctorAppointments(doctor.getId()));
    }

    // LOGGED-IN PATIENT Appointments
    @GetMapping("/patient/my-appointments")
    public ResponseEntity<?> myPatientAppointments() {
        System.out.println("DEBUG: Entering myPatientAppointments");
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getName().equals("anonymousUser")) {
            System.out.println("DEBUG: Not authenticated");
            return ResponseEntity.status(401).body("Authentication required");
        }

        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return ResponseEntity.status(404).body("User not found");

        // Resolve or Auto-Create Patient
        Patient patient = resolvePatient(user);

        return ResponseEntity.ok(appointmentService.getPatientAppointments(patient.getId()));
    }

    // Doctor views appointments (Legacy/Admin mostly, or specific)
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> doctorAppointments(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getDoctorAppointments(doctorId));
    }

    // Patient views appointments (Legacy/Admin)
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> patientAppointments(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getPatientAppointments(patientId));
    }

    // Doctor accepts/rejects
    @PutMapping("/{id}/status")
    public ResponseEntity<Appointment> updateStatus(
            @PathVariable Long id,
            @RequestParam AppointmentStatus status) {

        Appointment updated = appointmentService.updateStatus(id, status);
        if (updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

}