package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Total bill amount
    private double totalAmount;

    // How much patient has paid
    private double paidAmount = 0.0;

    // Pending amount (total - paid)
    private double dueAmount = 0.0;

    // Status: PAID, PARTIAL, UNPAID, CANCELLED
    @Column(length = 20)
    private String paymentStatus;

    @Temporal(TemporalType.TIMESTAMP)
    private Date billDate;

    // Whether bill includes insurance coverage
    private Boolean insuranceApplied = false;

    // Insurance company name
    @Column(length = 100)
    private String insuranceProvider;

    // Insurance coverage percentage (e.g., 80%)
    private Integer insuranceCoveragePercent;

    // Notes (new field)
    @Column(columnDefinition = "TEXT")
    private String notes;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // Link to admission if bill belongs to an admission (new)
    @ManyToOne
    @JoinColumn(name = "admission_id")
    private Admission admission;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
