package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Role save(Role role) {
        return roleRepo.save(role);
    }

    @Override
    public List<Role> getAll() {
        return roleRepo.findAll();
    }

    @Override
    public Role getById(Long id) {
        return roleRepo.findById(id).orElseThrow();
    }

    @Override
    public Role update(Long id, Role role) {
        Role existing = getById(id);
        existing.setRoleName(role.getRoleName());
        return roleRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        roleRepo.deleteById(id);
    }

    @Override
    public Page<Role> getPaginated(int page, int size) {
        return roleRepo.findAll(PageRequest.of(page, size, Sort.by("id")));
    }
}
