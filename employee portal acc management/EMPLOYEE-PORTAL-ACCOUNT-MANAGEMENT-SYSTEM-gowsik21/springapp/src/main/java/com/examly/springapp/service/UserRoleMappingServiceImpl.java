package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo repo;

    @Override
    public UserRoleMapping save(UserRoleMapping mapping) {
        return repo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<UserRoleMapping> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public UserRoleMapping update(Long id, UserRoleMapping mapping) {
        UserRoleMapping existing = repo.findById(id).orElseThrow();
        existing.setUser(mapping.getUser());
        existing.setRole(mapping.getRole());
        return repo.save(existing);
    }

    @Override
    public List<UserRoleMapping> getByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public Optional<UserRoleMapping> getByUserIdAndRoleId(Long userId, Long roleId) {
        return repo.findByUserIdAndRoleId(userId, roleId);
    }
}
