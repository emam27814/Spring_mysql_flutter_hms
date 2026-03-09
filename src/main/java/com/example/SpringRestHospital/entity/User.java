package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import javax.net.ssl.SSLSession;
import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Username for login
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // Password (hashed)
    @Column(nullable = false, length = 255)
    private String password;

    // User full name
    @Column(length = 100)
    private String fullName;

    // Email
    @Column(length = 100, unique = true)
    private String email;

    // Phone number
    @Column(length = 20)
    private String phone;

    // Account status
    @Column(length = 20)
    private String status = "ACTIVE";

    // Last login
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastLogin;

    // Roles (Many-to-Many)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles;

    // Audit fields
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

    /* ===============================
       ✅ COMPATIBILITY METHODS
       Used by UserService
       =============================== */

    // maps to fullName
    public String getName() {
        return this.fullName;
    }

    public void setName(String name) {
        this.fullName = name;
    }

    // returns first role (for service compatibility)
    public Role getRole() {
        if (roles == null || roles.isEmpty()) {
            return null;
        }
        return roles.get(0);
    }

    // sets a single role into role list
    public void setRole(Role role) {
        this.roles = List.of(role);
    }
}
