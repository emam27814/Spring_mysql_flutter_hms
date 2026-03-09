package com.example.SpringRestHospital.controller;

import com.example.SpringRestHospital.entity.TestReport;
import com.example.SpringRestHospital.services.TestReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/test-reports")
@Tag(name = "Test Report", description = "CRUD operations for Test Reports")
public class TestReportController {

    private final TestReportService testReportService;

    public TestReportController(TestReportService testReportService) {
        this.testReportService = testReportService;
    }

    @PostMapping
    @Operation(summary = "Create a new test report")
    public ResponseEntity<TestReport> createReport(@RequestBody TestReport report) {
        return ResponseEntity.ok(testReportService.createTestReport(report));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get test report by ID")
    public ResponseEntity<TestReport> getReport(@PathVariable Long id) {
        TestReport report = testReportService.getTestReportById(id);
        if (report != null) return ResponseEntity.ok(report);
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    @Operation(summary = "Get all test reports")
    public ResponseEntity<List<TestReport>> getAllReports() {
        return ResponseEntity.ok(testReportService.getAllTestReports());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update test report by ID")
    public ResponseEntity<TestReport> updateReport(@PathVariable Long id, @RequestBody TestReport report) {
        TestReport updated = testReportService.updateTestReport(id, report);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete test report by ID")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        testReportService.deleteTestReport(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get test reports by patient ID")
    public ResponseEntity<List<TestReport>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(testReportService.findByPatientId(patientId));
    }

    @GetMapping("/lab-test/{labTestId}")
    @Operation(summary = "Get test reports by lab test ID")
    public ResponseEntity<List<TestReport>> getByLabTest(@PathVariable Long labTestId) {
        return ResponseEntity.ok(testReportService.findByLabTestId(labTestId));
    }
}
