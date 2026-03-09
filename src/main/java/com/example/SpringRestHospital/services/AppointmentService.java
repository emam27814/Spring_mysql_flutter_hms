package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Appointment;
import com.example.SpringRestHospital.enums.AppointmentStatus;
import com.example.SpringRestHospital.repository.AppointmentRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // Patient books doctor
    public Appointment createAppointment(Appointment appointment) {
        appointment.setStatus(AppointmentStatus.PENDING);
        return appointmentRepository.save(appointment);
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Doctor accepts / rejects
    public Appointment updateStatus(Long id, AppointmentStatus status) {
        Appointment appt = appointmentRepository.findById(id).orElse(null);
        if (appt == null) return null;

        appt.setStatus(status);
        return appointmentRepository.save(appt);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    public List<Appointment> getDoctorAppointments(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

}
