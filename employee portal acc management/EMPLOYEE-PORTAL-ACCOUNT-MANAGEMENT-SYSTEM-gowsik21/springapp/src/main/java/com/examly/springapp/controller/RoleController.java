package com.examly.springapp.controller;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleRepo roleRepo;

    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody(required = false) Role role) {
        if (role == null || role.getRoleName() == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(roleRepo.save(role), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
        return roleRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
        return roleRepo.findById(id).map(r -> {
            r.setRoleName(role.getRoleName());
            return ResponseEntity.ok(roleRepo.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Pagination (Day 9)
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Role>> paginate(@PathVariable int page, @PathVariable int size) {
        Page<Role> result = roleRepo.findAll(PageRequest.of(page, size, Sort.by("id")));
        return ResponseEntity.ok(result);
    }
}
