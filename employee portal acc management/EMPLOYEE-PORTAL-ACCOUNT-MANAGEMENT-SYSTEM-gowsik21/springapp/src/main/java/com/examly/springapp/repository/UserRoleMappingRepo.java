package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.UserRoleMapping;
import java.util.*;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping, Long> {

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id = :userId")
    List<UserRoleMapping> findByUserId(Long userId);

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id = :userId AND u.role.id = :roleId")
    Optional<UserRoleMapping> findByUserIdAndRoleId(Long userId, Long roleId);
}
