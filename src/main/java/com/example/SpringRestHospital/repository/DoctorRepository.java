package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findBySpecialization(String specialization);

    List<Doctor> findByDepartmentId(Long departmentId);

    boolean existsByEmail(String email);

    java.util.Optional<Doctor> findByEmail(String email);
}
