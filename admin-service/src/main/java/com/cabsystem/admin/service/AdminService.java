package com.cabsystem.admin.service;

import com.cabsystem.admin.dto.*;
import com.cabsystem.admin.model.Admin;
import com.cabsystem.admin.repository.AdminRepository;
import com.cabsystem.admin.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public ApiResponse register(AdminRegistrationRequest request) {
        try {
            if (request == null || request.getEmail() == null || request.getPassword() == null) {
                return new ApiResponse(false, "Email and password are required");
            }
            String email = request.getEmail().trim().toLowerCase();
            if (adminRepository.existsByEmail(email)) {
                return new ApiResponse(false, "Admin already exists with this email");
            }

            Admin admin = new Admin();
            admin.setName(request.getName() == null ? "Admin" : request.getName().trim());
            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode(request.getPassword()));

            Admin saved = adminRepository.save(admin);

            // Issue token right after registration (optional but convenient)
            String token = jwtUtil.generateToken(saved.getId(), saved.getEmail());

            LoginResponse resp = new LoginResponse(true, "Admin registered successfully", saved.getId(), saved.getEmail(), token, "ADMIN");
            return new ApiResponse(true, "Admin registered", resp);
        } catch (Exception e) {
            return new ApiResponse(false, "Registration failed: " + e.getMessage());
        }
    }

    public LoginResponse login(LoginRequest request) {
        try {
            if (request == null || request.getEmail() == null || request.getPassword() == null) {
                return new LoginResponse(false, "Email and password are required");
            }
            String email = request.getEmail().trim().toLowerCase();

            Admin admin = adminRepository.findByEmail(email)
                    .orElse(null);
            if (admin == null) {
                return new LoginResponse(false, "Invalid credentials");
            }

            if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
                return new LoginResponse(false, "Invalid credentials");
            }

            String token = jwtUtil.generateToken(admin.getId(), admin.getEmail());
            return new LoginResponse(true, "Login successful", admin.getId(), admin.getEmail(), token, "ADMIN");
        } catch (Exception e) {
            return new LoginResponse(false, "Login failed: " + e.getMessage());
        }
    }

    public AdminProfileResponse getProfile(Long adminId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        return new AdminProfileResponse(admin.getId(), admin.getName(), admin.getEmail(), admin.getCreatedAt());
    }
}
