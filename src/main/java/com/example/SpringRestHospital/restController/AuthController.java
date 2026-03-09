package com.example.SpringRestHospital.restController;

import com.example.SpringRestHospital.dtos.*;
import com.example.SpringRestHospital.entity.*;
import com.example.SpringRestHospital.repository.*;
import com.example.SpringRestHospital.sequrity.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

        private final AuthenticationManager authenticationManager;
        private final JwtUtil jwtUtil;
        private final UserRepository userRepository;
        private final RoleRepository roleRepository;
        private final PasswordEncoder passwordEncoder;
        private final PatientRepository patientRepository;

        public AuthController(AuthenticationManager authenticationManager,
                        JwtUtil jwtUtil,
                        UserRepository userRepository,
                        RoleRepository roleRepository,
                        PasswordEncoder passwordEncoder,
                        PatientRepository patientRepository) {
                this.authenticationManager = authenticationManager;
                this.jwtUtil = jwtUtil;
                this.userRepository = userRepository;
                this.roleRepository = roleRepository;
                this.passwordEncoder = passwordEncoder;
                this.patientRepository = patientRepository;
        }

        // 🔐 LOGIN
        @PostMapping("/login")
        public JwtResponse login(@RequestBody LoginRequest request) {

                Authentication authentication = authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                request.getUsername(), request.getPassword()));

                SecurityContextHolder.getContext().setAuthentication(authentication);

                String token = jwtUtil.generateToken(request.getUsername());

                User user = userRepository.findByUsername(request.getUsername())
                                .orElseThrow();

                List<String> roles = user.getRoles().stream()
                                .map(Role::getRoleName)
                                .collect(Collectors.toList());

                return new JwtResponse(token, roles);
        }

        // 📝 SIGNUP
        // 📝 SIGNUP
        @PostMapping("/signup")
        public org.springframework.http.ResponseEntity<?> signup(@RequestBody SignupRequest request) {

                if (userRepository.existsByUsername(request.getUsername())) {
                        return org.springframework.http.ResponseEntity
                                        .badRequest()
                                        .body(java.util.Collections.singletonMap("message",
                                                        "Username already exists!"));
                }

                if (userRepository.existsByEmail(request.getEmail())) {
                        return org.springframework.http.ResponseEntity
                                        .badRequest()
                                        .body(java.util.Collections.singletonMap("message", "Email already exists!"));
                }

                Role role = roleRepository.findByRoleName("ROLE_PATIENT")
                                .orElseThrow(() -> new RuntimeException("Default role not found"));

                User user = new User();
                user.setUsername(request.getUsername());
                user.setPassword(passwordEncoder.encode(request.getPassword()));
                user.setFullName(request.getFullName());
                user.setEmail(request.getEmail());
                user.setPhone(request.getPhone());
                user.setStatus("ACTIVE");
                user.setRoles(List.of(role));

                userRepository.save(user);

                // Create Patient record if role is ROLE_PATIENT
                if (role.getRoleName().equals("ROLE_PATIENT")) {
                        Patient patient = new Patient();
                        patient.setFullName(request.getFullName());
                        patient.setEmail(request.getEmail());
                        patient.setPhone(request.getPhone());
                        patient.setRegistrationDate(new java.util.Date());
                        patientRepository.save(patient);
                }

                return org.springframework.http.ResponseEntity
                                .ok(java.util.Collections.singletonMap("message", "User registered successfully!"));
        }
}
