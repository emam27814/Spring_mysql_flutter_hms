package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Appointment;
import com.example.SpringRestHospital.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Date;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Patient appointments
    List<Appointment> findByPatientId(Long patientId);

    // Doctor appointments
    List<Appointment> findByDoctorId(Long doctorId);

    // By status
    List<Appointment> findByStatus(AppointmentStatus status);

    // Doctor + status (very useful)
    List<Appointment> findByDoctorIdAndStatus(Long doctorId, AppointmentStatus status);

    // Patient + status
    List<Appointment> findByPatientIdAndStatus(Long patientId, AppointmentStatus status);
}
