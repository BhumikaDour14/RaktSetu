package com.blooddonation.backend.repository;

import com.blooddonation.backend.model.BloodCamp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BloodCampRepository extends JpaRepository<BloodCamp, Long> {

    // GET ALL CAMPS BY CITY
    @Query(value = "SELECT * FROM blood_camps WHERE city = :city", nativeQuery = true)
    List<BloodCamp> findByCity(@Param("city") String city);

    // GET ALL UPCOMING CAMPS
    @Query(value = "SELECT * FROM blood_camps WHERE camp_date >= CURDATE() ORDER BY camp_date ASC", nativeQuery = true)
    List<BloodCamp> findUpcomingCamps();

    // GET CAMPS BY HOSPITAL
    @Query(value = "SELECT * FROM blood_camps WHERE hospital_name = :hospitalName", nativeQuery = true)
    List<BloodCamp> findByHospitalName(@Param("hospitalName") String hospitalName);

    // GET CAMPS WITH AVAILABLE SLOTS
    @Query(value = "SELECT * FROM blood_camps WHERE registered_donors < max_capacity AND camp_date >= CURDATE()", nativeQuery = true)
    List<BloodCamp> findCampsWithAvailableSlots();

    // GET CAMPS BY CITY WITH AVAILABLE SLOTS
    @Query(value = "SELECT * FROM blood_camps WHERE city = :city AND registered_donors < max_capacity AND camp_date >= CURDATE()", nativeQuery = true)
    List<BloodCamp> findAvailableCampsByCity(@Param("city") String city);
}
