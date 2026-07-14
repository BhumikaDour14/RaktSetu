package com.blooddonation.backend.repository;

import com.blooddonation.backend.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {

    // GET ALL DONATIONS BY USER
    @Query(value = "SELECT * FROM donations WHERE user_id = :userId", nativeQuery = true)
    List<Donation> findByUserId(@Param("userId") Long userId);

    // GET ALL SCHEDULED DONATIONS
    @Query(value = "SELECT * FROM donations WHERE status = 'SCHEDULED'", nativeQuery = true)
    List<Donation> findAllScheduled();

    // GET DONATIONS BY BLOOD GROUP
    @Query(value = "SELECT * FROM donations WHERE blood_group = :bloodGroup", nativeQuery = true)
    List<Donation> findByBloodGroup(@Param("bloodGroup") String bloodGroup);

    // GET DONATIONS BY HOSPITAL
    @Query(value = "SELECT * FROM donations WHERE hospital_name = :hospitalName", nativeQuery = true)
    List<Donation> findByHospitalName(@Param("hospitalName") String hospitalName);

    // COUNT COMPLETED DONATIONS BY USER
    @Query(value = "SELECT COUNT(*) FROM donations WHERE user_id = :userId AND status = 'COMPLETED'", nativeQuery = true)
    Long countCompletedByUserId(@Param("userId") Long userId);
}