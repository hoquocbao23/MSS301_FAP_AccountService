package com.sba302.s1accountserviceproject.controller;

import com.sba302.s1accountserviceproject.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/role")
public class RoleController {
    private final RoleRepository roleRepository;

    @GetMapping()
    public ResponseEntity<?> getAllRoles() {
        return ResponseEntity.ok(roleRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoleById(@PathVariable int id) {
        return ResponseEntity.ok(roleRepository.findById(id));
    }

    @GetMapping("/name/{roleName}")
    public ResponseEntity<?> getRoleByName(@PathVariable String roleName) {
        return ResponseEntity.ok(roleRepository.findByRoleName(roleName));
    }
}