package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile save(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAll() {
        return profileRepo.findAll();
    }

    @Override
    public Profile getById(Long id) {
        return profileRepo.findById(id).orElseThrow();
    }

    @Override
    public Profile update(Long id, Profile profile) {
        Profile existing = getById(id);
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setAddress(profile.getAddress());
        existing.setDob(profile.getDob());
        existing.setGender(profile.getGender());
        return profileRepo.save(existing);
    }

    @Override
    public List<Profile> getByName(String name) {
        return profileRepo.findByFirstName(name);
    }

    @Override
    public List<Profile> getByNameAndAddress(String name, String address) {
        return profileRepo.findByNameAndAddress(name, address);
    }
}
