package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@Table(name = "roles")
@AllArgsConstructor
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Role name, e.g., ADMIN, DOCTOR, NURSE, PATIENT
    @Column(nullable = false, unique = true, length = 50)
    private String roleName;

    // Description of role (NEW)
    @Column(length = 255)
    private String description;

    // Active / Inactive role (NEW)
    private Boolean active = true;

    // Audit fields
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date createdAt = new Date();
//
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date updatedAt = new Date();


    @Temporal(TemporalType.TIMESTAMP)
    @Column(updatable = false)
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = new Date();
        updatedAt = new Date();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = new Date();
    }


}
