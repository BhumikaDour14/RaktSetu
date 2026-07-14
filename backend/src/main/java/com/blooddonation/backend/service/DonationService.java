package com.blooddonation.backend.service;

import com.blooddonation.backend.model.BloodCamp;
import com.blooddonation.backend.model.Donation;
import com.blooddonation.backend.model.User;
import com.blooddonation.backend.repository.BloodCampRepository;
import com.blooddonation.backend.repository.DonationRepository;
import com.blooddonation.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DonationService {

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BloodCampRepository bloodCampRepository;

    // SCHEDULE A DONATION
    public String scheduleDonation(Long userId, Donation donation) {

        // SELECT * FROM users WHERE id = ?
        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return "User not found!";
        }

        // Set user and blood group
        donation.setUser(user);
        donation.setBloodGroup(user.getBloodGroup());

        // INSERT INTO donations (...) VALUES (...)
        donationRepository.save(donation);

        return "Donation scheduled successfully!";
    }

    // GET ALL DONATIONS BY USER
    public List<Donation> getUserDonations(Long userId) {
        // SELECT * FROM donations WHERE user_id = ?
        return donationRepository.findByUserId(userId);
    }

    // CANCEL A DONATION
    public String cancelDonation(Long donationId) {
        Donation donation = donationRepository.findById(donationId).orElse(null);

        if (donation == null) {
            return "Donation not found!";
        }

        // UPDATE donations SET status = 'CANCELLED' WHERE id = ?
        donation.setStatus(Donation.Status.CANCELLED);
        donationRepository.save(donation);

        return "Donation cancelled!";
    }

    // GET ALL UPCOMING CAMPS
    public List<BloodCamp> getUpcomingCamps() {
        // SELECT * FROM blood_camps WHERE camp_date >= CURDATE()
        return bloodCampRepository.findUpcomingCamps();
    }

    // GET CAMPS BY CITY
    public List<BloodCamp> getCampsByCity(String city) {
        // SELECT * FROM blood_camps WHERE city = ?
        return bloodCampRepository.findAvailableCampsByCity(city);
    }

    // REGISTER FOR A CAMP
    public String registerForCamp(Long campId, Long userId) {
        BloodCamp camp = bloodCampRepository.findById(campId).orElse(null);

        if (camp == null) {
            return "Camp not found!";
        }

        // CHECK IF CAMP IS FULL
        // SELECT registered_donors, max_capacity FROM blood_camps WHERE id = ?
        if (camp.getRegisteredDonors() >= camp.getMaxCapacity()) {
            return "Camp is full!";
        }

        // UPDATE blood_camps SET registered_donors = registered_donors + 1
        camp.setRegisteredDonors(camp.getRegisteredDonors() + 1);
        bloodCampRepository.save(camp);

        // Also schedule a donation for this camp
        Donation donation = new Donation();
        donation.setCampId(campId);
        scheduleDonation(userId, donation);

        return "Registered for camp successfully!";
    }
}
