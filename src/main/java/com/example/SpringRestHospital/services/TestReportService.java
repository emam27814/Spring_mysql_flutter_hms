package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.TestReport;
import com.example.SpringRestHospital.repository.TestReportRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TestReportService {

    private final TestReportRepository testReportRepository;

    public TestReportService(TestReportRepository testReportRepository) {
        this.testReportRepository = testReportRepository;
    }

    public TestReport createTestReport(TestReport testReport) {
        return testReportRepository.save(testReport);
    }

    public TestReport getTestReportById(Long id) {
        return testReportRepository.findById(id).orElse(null);
    }

    public List<TestReport> getAllTestReports() {
        return testReportRepository.findAll();
    }

    public TestReport updateTestReport(Long id, TestReport testReport) {
        Optional<TestReport> existing = testReportRepository.findById(id);
        if (existing.isPresent()) {
            testReport.setId(id);
            return testReportRepository.save(testReport);
        }
        return null;
    }

    public void deleteTestReport(Long id) {
        testReportRepository.deleteById(id);
    }

    // Custom queries
    public List<TestReport> findByPatientId(Long patientId) {
        return testReportRepository.findByPatientId(patientId);
    }

    public List<TestReport> findByLabTestId(Long testId) {
        return testReportRepository.findByLabTestId(testId);
    }

    public List<TestReport> findByTestDate(Date date) {
        return testReportRepository.findByTestDate(date);
    }
}
