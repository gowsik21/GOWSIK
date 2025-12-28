package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;

import java.util.List;
import java.util.Optional;

public interface UserRoleMappingService {
    UserRoleMapping save(UserRoleMapping mapping);
    List<UserRoleMapping> getAll();
    Optional<UserRoleMapping> getById(Long id);
    UserRoleMapping update(Long id, UserRoleMapping mapping);
    List<UserRoleMapping> getByUserId(Long userId);
    Optional<UserRoleMapping> getByUserIdAndRoleId(Long userId, Long roleId);
}
