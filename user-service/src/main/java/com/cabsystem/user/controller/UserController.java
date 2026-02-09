package com.cabsystem.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cabsystem.user.dto.ApiResponse;
import com.cabsystem.user.dto.LoginRequest;
import com.cabsystem.user.dto.LoginResponse;
import com.cabsystem.user.dto.UpdateProfileRequest;
import com.cabsystem.user.dto.UserAdminDto;
import com.cabsystem.user.dto.UserProfileResponse;
import com.cabsystem.user.dto.UserRegistrationRequest;
import com.cabsystem.user.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody UserRegistrationRequest request) {
        ApiResponse response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{userId}/profile")
    public ResponseEntity<UserProfileResponse> getProfile(@PathVariable Long userId) {
        UserProfileResponse response = userService.getUserProfile(userId);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{userId}/profile")
    public ResponseEntity<ApiResponse> updateProfile(
            @PathVariable Long userId,
            @RequestBody UpdateProfileRequest request) {
        ApiResponse response = userService.updateProfile(userId, request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/{userId}/increment-rides")
    public ResponseEntity<ApiResponse> incrementRides(@PathVariable Long userId) {
        ApiResponse response = userService.incrementRideCount(userId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/admin/users")
    public List<UserAdminDto> getAllUsersForAdmin() {
        return userService.getAllUsersForAdmin();
    }
     
    @GetMapping("/admin/users/{id}")
    public UserAdminDto getUserByIdForAdmin(@PathVariable Long id) {
        return userService.getUserByIdForAdmin(id);
    }

    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("User Service is running");
    }
}
