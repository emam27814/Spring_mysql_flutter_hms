package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "test_reports")
public class TestReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Date & time when test was performed
    @Temporal(TemporalType.TIMESTAMP)
    private Date testDate = new Date();

    // Test result summary
    @Column(columnDefinition = "TEXT")
    private String result;

    // Normal range / reference values (NEW)
    @Column(length = 255)
    private String referenceRange;

    // Notes by lab technician / doctor (NEW)
    @Column(columnDefinition = "TEXT")
    private String notes;

    // Attachments / report file path (NEW)
    @Column(length = 255)
    private String reportFilePath;

    // Status: PENDING, COMPLETED, VERIFIED (NEW)
    @Column(length = 20)
    private String status = "PENDING";

    // Relations ------------------------------------
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "lab_test_id")
    private LabTest labTest;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
