package com.example.SpringRestHospital.restController;

import com.example.SpringRestHospital.dtos.RoleCreateRequest;
import com.example.SpringRestHospital.dtos.RoleUpdateRequest;
import com.example.SpringRestHospital.entity.Role;
import com.example.SpringRestHospital.entity.User;
import com.example.SpringRestHospital.repository.RoleRepository;
import com.example.SpringRestHospital.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
//@CrossOrigin(origins = "*", maxAge = 3600)
//@PreAuthorize("hasRole('ADMIN')")  // Fixed: changed USER to ADMIN
@PreAuthorize("hasAuthority('ROLE_ADMIN')")  // Use hasAuthority with full name
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    // GET ALL ROLES
    @GetMapping("/roles")
    public ResponseEntity<List<Role>> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        return ResponseEntity.ok(roles);
    }

    // CREATE NEW ROLE
    @PostMapping("/roles")
    public ResponseEntity<Role> createRole(@RequestBody RoleCreateRequest createRequest) {
        if (roleRepository.existsByRoleName(createRequest.roleName())) {
            return ResponseEntity.badRequest().build();
        }

        Role role = new Role();
        role.setRoleName(createRequest.roleName());
        role.setDescription(createRequest.roleDescription());

        Role savedRole = roleRepository.save(role);
        return ResponseEntity.ok(savedRole);
    }

    // UPDATE USER ROLES
    @PutMapping("/users/{username}/roles")
    public ResponseEntity<User> updateUserRoles(
            @PathVariable String username,
            @RequestBody RoleUpdateRequest roleUpdateRequest) {

        Optional<User> existingUser = userRepository.findByUsername(username);
        if (existingUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = existingUser.get();
        List<Role> newRoles = new ArrayList<>();

        for (String roleName : roleUpdateRequest.roles()) {
            Optional<Role> role = roleRepository.findByRoleName(roleName);
            if (role.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            newRoles.add(role.get());
        }

        user.setRoles(newRoles);
        User updatedUser = userRepository.save(user);

        return ResponseEntity.ok(updatedUser);
    }

    // GET USERS BY ROLE
    @GetMapping("/roles/{roleName}/users")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String roleName) {
        Optional<Role> role = roleRepository.findByRoleName(roleName);
        if (role.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<User> users = userRepository.findAll().stream()
                .filter(user -> user.getRoles().contains(role.get()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }


}

