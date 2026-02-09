package com.cabsystem.driver.controller;

import com.cabsystem.driver.dto.LoginRequest;
import com.cabsystem.driver.dto.LoginResponse;
import com.cabsystem.driver.dto.RegisterRequest;
import com.cabsystem.driver.model.Driver;
import com.cabsystem.driver.repository.DriverRepository;
import com.cabsystem.driver.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/drivers")
public class AuthController {
    
    @Autowired
    private DriverRepository driverRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        System.out.println("=== DRIVER REGISTRATION ===");
        System.out.println("Email: " + request.getEmail());
        
        if (driverRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered");
        }
        
        Driver driver = new Driver();
        driver.setName(request.getName());
        driver.setEmail(request.getEmail());
        driver.setPassword(passwordEncoder.encode(request.getPassword()));
        driver.setMobile(request.getMobile());
        driver.setVehicleNumber(request.getVehicleNumber());
        driver.setVehicleType(request.getVehicleType());
        driver.setVehicleModel(request.getVehicleModel());
        driver.setVehicleColor(request.getVehicleColor());
        driver.setLicenseNumber(request.getLicenseNumber());
        
        Driver savedDriver = driverRepository.save(driver);
        
        String token = jwtUtil.generateToken(savedDriver.getEmail(), "DRIVER", savedDriver.getId().toString());
        
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setDriverId(savedDriver.getId());
        response.setName(savedDriver.getName());
        response.setEmail(savedDriver.getEmail());
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        System.out.println("=== DRIVER LOGIN ===");
        System.out.println("Email: " + request.getEmail());
        
        Optional<Driver> driverOpt = driverRepository.findByEmail(request.getEmail());
        
        if (!driverOpt.isPresent()) {
            System.out.println("Driver not found");
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        
        Driver driver = driverOpt.get();
        
        if (!passwordEncoder.matches(request.getPassword(), driver.getPassword())) {
            System.out.println("Invalid password");
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        
        String token = jwtUtil.generateToken(driver.getEmail(), "DRIVER", driver.getId().toString());
        
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setDriverId(driver.getId());
        response.setName(driver.getName());
        response.setEmail(driver.getEmail());
        
        System.out.println("Login successful - Driver ID: " + driver.getId());
        
        return ResponseEntity.ok(response);
    }
}
