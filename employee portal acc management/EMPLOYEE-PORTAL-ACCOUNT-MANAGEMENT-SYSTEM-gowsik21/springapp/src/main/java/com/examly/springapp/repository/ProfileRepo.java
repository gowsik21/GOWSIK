package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Profile;
import java.util.List;

@Repository
public interface ProfileRepo extends JpaRepository<Profile, Long> {

    List<Profile> findByFirstName(String firstName);

    @Query("SELECT p FROM Profile p WHERE p.firstName = :name AND p.address = :address")
    List<Profile> findByNameAndAddress(String name, String address);
}
