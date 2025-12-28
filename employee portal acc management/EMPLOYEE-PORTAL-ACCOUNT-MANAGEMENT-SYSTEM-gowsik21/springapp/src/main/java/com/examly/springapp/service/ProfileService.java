package com.examly.springapp.service;

import com.examly.springapp.model.Profile;

import java.util.List;

public interface ProfileService {
    Profile save(Profile profile);
    List<Profile> getAll();
    Profile getById(Long id);
    Profile update(Long id, Profile profile);
    List<Profile> getByName(String name);
    List<Profile> getByNameAndAddress(String name, String address);
}
