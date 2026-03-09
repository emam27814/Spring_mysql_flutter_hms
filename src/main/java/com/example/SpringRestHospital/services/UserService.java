package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Role;
import com.example.SpringRestHospital.entity.User;
import com.example.SpringRestHospital.repository.RoleRepository;
import com.example.SpringRestHospital.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ FIXED UPDATE METHOD
    public User updateUser(Long id, User request) {

        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (request.getName() != null) {
            existing.setName(request.getName());
        }

        if (request.getUsername() != null) {
            existing.setUsername(request.getUsername());
        }

        if (request.getEmail() != null) {
            existing.setEmail(request.getEmail());
        }

        // ✅ VERY IMPORTANT FIX (Role)
        if (request.getRole() != null && request.getRole().getId() != null) {
            Role role = roleRepository.findById(request.getRole().getId())
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            existing.setRole(role);
        }

        return userRepository.save(existing);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
