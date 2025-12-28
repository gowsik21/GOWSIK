package com.examly.springapp.controller;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileRepo profileRepo;

    @PostMapping
    public ResponseEntity<Profile> addProfile(@RequestBody Profile profile) {
        return new ResponseEntity<>(profileRepo.save(profile), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getAllProfiles() {
        return ResponseEntity.ok(profileRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfileById(@PathVariable Long id) {
        return profileRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> updateProfile(@PathVariable Long id, @RequestBody Profile profile) {
        return profileRepo.findById(id).map(p -> {
            p.setFirstName(profile.getFirstName());
            p.setLastName(profile.getLastName());
            p.setAddress(profile.getAddress());
            p.setDob(profile.getDob());
            p.setGender(profile.getGender());
            return ResponseEntity.ok(profileRepo.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    // JPQL – Day 12
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Profile>> getByName(@PathVariable String name) {
        return ResponseEntity.ok(profileRepo.findByFirstName(name));
    }

    @GetMapping("/search/{name}/{address}")
    public ResponseEntity<List<Profile>> getByNameAndAddress(
            @PathVariable String name,
            @PathVariable String address) {
        return ResponseEntity.ok(profileRepo.findByNameAndAddress(name, address));
    }
}
