package com.blooddonation.backend.controller;

import com.blooddonation.backend.model.BloodCamp;
import com.blooddonation.backend.model.Donation;
import com.blooddonation.backend.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "http://localhost:3000")
public class DonationController {

    @Autowired
    private DonationService donationService;

    // SCHEDULE A DONATION
    // POST http://localhost:8080/api/donations/schedule/{userId}
    @PostMapping("/schedule/{userId}")
    public ResponseEntity<String> scheduleDonation(
            @PathVariable Long userId,
            @RequestBody Donation donation) {
        String result = donationService.scheduleDonation(userId, donation);
        return ResponseEntity.ok(result);
    }

    // GET ALL DONATIONS BY USER
    // GET http://localhost:8080/api/donations/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Donation>> getUserDonations(@PathVariable Long userId) {
        List<Donation> donations = donationService.getUserDonations(userId);
        return ResponseEntity.ok(donations);
    }

    // CANCEL A DONATION
    // PUT http://localhost:8080/api/donations/cancel/{donationId}
    @PutMapping("/cancel/{donationId}")
    public ResponseEntity<String> cancelDonation(@PathVariable Long donationId) {
        String result = donationService.cancelDonation(donationId);
        return ResponseEntity.ok(result);
    }

    // GET ALL UPCOMING CAMPS
    // GET http://localhost:8080/api/donations/camps
    @GetMapping("/camps")
    public ResponseEntity<List<BloodCamp>> getUpcomingCamps() {
        List<BloodCamp> camps = donationService.getUpcomingCamps();
        return ResponseEntity.ok(camps);
    }

    // GET CAMPS BY CITY
    // GET http://localhost:8080/api/donations/camps/{city}
    @GetMapping("/camps/{city}")
    public ResponseEntity<List<BloodCamp>> getCampsByCity(@PathVariable String city) {
        List<BloodCamp> camps = donationService.getCampsByCity(city);
        return ResponseEntity.ok(camps);
    }

    // REGISTER FOR A CAMP
    // POST http://localhost:8080/api/donations/camps/register/{campId}/{userId}
    @PostMapping("/camps/register/{campId}/{userId}")
    public ResponseEntity<String> registerForCamp(
            @PathVariable Long campId,
            @PathVariable Long userId) {
        String result = donationService.registerForCamp(campId, userId);
        return ResponseEntity.ok(result);
    }
}