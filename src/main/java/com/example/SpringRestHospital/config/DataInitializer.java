package com.example.SpringRestHospital.config;


import com.example.SpringRestHospital.entity.*;
import com.example.SpringRestHospital.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // ✅ Create Roles
        List<String> roles = List.of(
                "ROLE_ADMIN",
                "ROLE_DOCTOR",
                "ROLE_NURSE",
                "ROLE_PATIENT"
        );

        for (String r : roles) {
            roleRepository.findByRoleName(r)
                    .orElseGet(() -> {
                        Role role = new Role();
                        role.setRoleName(r);
                        return roleRepository.save(role);
                    });
        }

        // ✅ Create Super Admin
        if (userRepository.findByUsername("admin").isEmpty()) {

            Role adminRole = roleRepository.findByRoleName("ROLE_ADMIN").orElseThrow();

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFullName("Super Admin");
            admin.setStatus("ACTIVE");
            admin.setRoles(List.of(adminRole));

            userRepository.save(admin);

            System.out.println("✅ Super Admin Created: admin / admin123");
        }
    }
}
