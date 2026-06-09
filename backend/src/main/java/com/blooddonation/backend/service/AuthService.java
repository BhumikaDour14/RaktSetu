package com.blooddonation.backend.service;

import com.blooddonation.backend.model.User;
import com.blooddonation.backend.repository.UserRepository;
import com.blooddonation.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER USER
    public String registerUser(User user) {

        // Check if email already exists
        // SELECT COUNT(*) > 0 FROM users WHERE email = ?
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered!";
        }

        // Encrypt password before saving
        // e.g. "Admin123" → "$2a$10$xK8Lm..."
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set role as USER by default
        user.setRole(User.Role.USER);

        // INSERT INTO users (...) VALUES (...)
        userRepository.save(user);

        return "Registration successful!";
    }

    // LOGIN USER
    public String loginUser(String email, String password) {

        // SELECT * FROM users WHERE email = ?
        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return "User not found!";
        }

        // Check if password matches encrypted password
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "Invalid password!";
        }

        // Generate JWT token
        return jwtUtil.generateToken(user.getEmail(), user.getRole().name());
    }
}