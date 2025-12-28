package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingRepo repo;

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping mapping) {
        return new ResponseEntity<>(repo.save(mapping), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAll() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> update(
            @PathVariable Long id,
            @RequestBody UserRoleMapping mapping) {
        return repo.findById(id).map(m -> {
            m.setUser(mapping.getUser());
            m.setRole(mapping.getRole());
            return ResponseEntity.ok(repo.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Day 11
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> list = repo.findByUserId(userId);
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    // Day 12
    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserAndRole(
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        return repo.findByUserIdAndRoleId(userId, roleId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }
}
