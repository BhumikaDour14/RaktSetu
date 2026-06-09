package com.blooddonation.backend.repository;

import com.blooddonation.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // SELECT * FROM users WHERE email = ?
    @Query(value = "SELECT * FROM users WHERE email = :email", nativeQuery = true)
    Optional<User> findByEmail(@Param("email") String email);

    // CHECK IF EMAIL ALREADY EXISTS
    @Query(value = "SELECT COUNT(*) > 0 FROM users WHERE email = :email", nativeQuery = true)
    Boolean existsByEmail(@Param("email") String email);

    // FIND AVAILABLE DONORS BY BLOOD GROUP AND CITY
    @Query(value = "SELECT * FROM users WHERE blood_group = :bloodGroup AND city = :city AND is_available_to_donate = true", nativeQuery = true)
    List<User> findAvailableDonorsByBloodGroupAndCity(
            @Param("bloodGroup") String bloodGroup,
            @Param("city") String city
    );

    // GET ALL USERS ONLY (NOT HOSPITALS OR ADMINS)
    @Query(value = "SELECT * FROM users WHERE role = 'USER'", nativeQuery = true)
    List<User> findAllUsers();

    // FIND USERS BY BLOOD GROUP FOR EMERGENCY NOTIFICATIONS
    @Query(value = "SELECT * FROM users WHERE blood_group = :bloodGroup AND is_available_to_donate = true", nativeQuery = true)
    List<User> findDonorsByBloodGroup(@Param("bloodGroup") String bloodGroup);
}