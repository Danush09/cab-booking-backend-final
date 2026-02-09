package com.cabsystem.admin.controller;

import com.cabsystem.admin.dto.*;
import com.cabsystem.admin.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody AdminRegistrationRequest request) {
        ApiResponse response = adminService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = adminService.login(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{adminId}/profile")
    public ResponseEntity<AdminProfileResponse> profile(@PathVariable Long adminId) {
        AdminProfileResponse response = adminService.getProfile(adminId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Admin Service is running");
    }
}
