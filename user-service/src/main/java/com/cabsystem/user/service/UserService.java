package com.cabsystem.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cabsystem.user.dto.ApiResponse;
import com.cabsystem.user.dto.LoginRequest;
import com.cabsystem.user.dto.LoginResponse;
import com.cabsystem.user.dto.UpdateProfileRequest;
import com.cabsystem.user.dto.UserAdminDto;
import com.cabsystem.user.dto.UserProfileResponse;
import com.cabsystem.user.dto.UserRegistrationRequest;
import com.cabsystem.user.model.User;
import com.cabsystem.user.repository.UserRepository;
import com.cabsystem.user.security.JwtUtil;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public ApiResponse registerUser(UserRegistrationRequest request) {
        try {
            if (userRepository.existsByEmail(request.getEmail())) {
                return new ApiResponse(false, "Email already registered");
            }
            
            if (userRepository.existsByMobile(request.getMobile())) {
                return new ApiResponse(false, "Mobile number already registered");
            }
            
            User user = new User();
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setMobile(request.getMobile());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setTotalRides(0);
            user.setIsActive(true);
            
            User savedUser = userRepository.save(user);
            
            return new ApiResponse(true, "Registration successful", savedUser.getId());
        } catch (Exception e) {
            return new ApiResponse(false, "Registration failed: " + e.getMessage());
        }
    }
    
    public LoginResponse login(LoginRequest request) {
        try {
            User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                throw new RuntimeException("Invalid password");
            }
            
            // Generate JWT token
            String token = jwtUtil.generateToken(user.getId(), user.getEmail(), "USER");
            
            return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getMobile(),
                user.getTotalRides(),
                token,
                "Login successful"
            );
        } catch (Exception e) {
            LoginResponse response = new LoginResponse();
            response.setMessage("Login failed: " + e.getMessage());
            return response;
        }
    }
    
    public UserProfileResponse getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return new UserProfileResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getMobile(),
            user.getTotalRides(),
            user.getProfileImage()
        );
    }
    
    public ApiResponse updateProfile(Long userId, UpdateProfileRequest request) {
        try {
            User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            user.setName(request.getName());
            user.setMobile(request.getMobile());
            
            userRepository.save(user);
            
            return new ApiResponse(true, "Profile updated successfully");
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    }
    
    public ApiResponse incrementRideCount(Long userId) {
        try {
            User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            user.setTotalRides(user.getTotalRides() + 1);
            userRepository.save(user);
            
            return new ApiResponse(true, "Ride count updated");
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
  }
    
    
    public List<UserAdminDto> getAllUsersForAdmin() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserAdminDto(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                ))
                .collect(Collectors.toList());
    }
     
    public UserAdminDto getUserByIdForAdmin(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
     
        return new UserAdminDto(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

}
