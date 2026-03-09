package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Role;
import com.example.SpringRestHospital.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

//    public Role updateRole(Long id, Role role) {
//        Optional<Role> existing = roleRepository.findById(id);
//        if (existing.isPresent()) {
//            role.setId(id);
//            return roleRepository.save(role);
//        }
//        return null;
//    }


    public Role updateRole(Long id, Role role) {

        Role existing = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // ✅ Check duplicate role name (but allow same role to keep its name)
        if (role.getRoleName() != null) {
            roleRepository.findByRoleName(role.getRoleName())
                    .ifPresent(found -> {
                        if (!found.getId().equals(id)) {
                            throw new RuntimeException("Role name already exists");
                        }
                    });
            existing.setRoleName(role.getRoleName());
        }

        if (role.getDescription() != null) {
            existing.setDescription(role.getDescription());
        }

        if (role.getActive() != null) {
            existing.setActive(role.getActive());
        }

        existing.setUpdatedAt(new Date());

        return roleRepository.save(existing);
    }



    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    // Custom query
    public Role findByRoleName(String roleName) {
        return roleRepository.findByRoleName(roleName).orElseThrow(() -> new RuntimeException("Role not found"));
    }
}
