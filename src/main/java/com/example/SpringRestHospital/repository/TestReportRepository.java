package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface TestReportRepository extends JpaRepository<TestReport, Long> {

    List<TestReport> findByPatientId(Long patientId);

    List<TestReport> findByLabTestId(Long testId);

    List<TestReport> findByTestDate(Date date);
}

