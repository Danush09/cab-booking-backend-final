package com.cabsystem.driver.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cabsystem.driver.dto.ApiResponse;
import com.cabsystem.driver.dto.DriverAdminDto;
import com.cabsystem.driver.dto.DriverBasicInfo;
import com.cabsystem.driver.dto.DriverLoginRequest;
import com.cabsystem.driver.dto.DriverLoginResponse;
import com.cabsystem.driver.dto.DriverProfileResponse;
import com.cabsystem.driver.dto.DriverRegistrationRequest;
import com.cabsystem.driver.dto.LocationUpdateRequest;
import com.cabsystem.driver.dto.UpdateVehicleRequest;
import com.cabsystem.driver.model.Driver;
import com.cabsystem.driver.repository.DriverRepository;
import com.cabsystem.driver.util.JwtUtil;
import com.cabsystem.driver.dto.DriverAdminDto;


@Service
public class DriverService {
    
    @Autowired
    private DriverRepository driverRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public ApiResponse registerDriver(DriverRegistrationRequest request) {
        try {
            if (driverRepository.existsByEmail(request.getEmail())) {
                return new ApiResponse(false, "Email already registered");
            }
            
            if (driverRepository.existsByMobile(request.getMobile())) {
                return new ApiResponse(false, "Mobile number already registered");
            }
            
            if (driverRepository.existsByVehicleNumber(request.getVehicleNumber())) {
                return new ApiResponse(false, "Vehicle number already registered");
            }
            
            if (driverRepository.existsByLicenseNumber(request.getLicenseNumber())) {
                return new ApiResponse(false, "License number already registered");
            }
            
            Driver driver = new Driver();
            driver.setName(request.getName());
            driver.setEmail(request.getEmail());
            driver.setMobile(request.getMobile());
            driver.setPassword(passwordEncoder.encode(request.getPassword()));
            driver.setVehicleNumber(request.getVehicleNumber());
            driver.setVehicleType(request.getVehicleType());
            driver.setVehicleModel(request.getVehicleModel());
            driver.setVehicleColor(request.getVehicleColor());
            driver.setLicenseNumber(request.getLicenseNumber());
            driver.setLicenseExpiry(request.getLicenseExpiry());
            driver.setIsAvailable(true);
            driver.setIsOnRide(false);
            driver.setTotalRides(0);
            driver.setTotalEarnings(0.0);
            driver.setPendingDues(0.0);
            driver.setPenaltyCount(0);
            driver.setRating(5.0);
            driver.setIsActive(true);
            
            Driver savedDriver = driverRepository.save(driver);
            
            return new ApiResponse(true, "Registration successful", savedDriver.getId());
        } catch (Exception e) {
            return new ApiResponse(false, "Registration failed: " + e.getMessage());
        }
    }
    
    public DriverLoginResponse login(DriverLoginRequest request) {
        try {
            Driver driver = driverRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            if (!passwordEncoder.matches(request.getPassword(), driver.getPassword())) {
                throw new RuntimeException("Invalid password");
            }
            
            // Generate JWT token
            String token = jwtUtil.generateToken(driver.getEmail(), "DRIVER", driver.getId().toString());
            
            return new DriverLoginResponse(
                driver.getId(),
                driver.getName(),
                driver.getEmail(),
                driver.getMobile(),
                driver.getVehicleNumber(),
                driver.getVehicleType(),
                driver.getTotalRides(),
                driver.getTotalEarnings(),
                token,
                "Login successful"
            );
        } catch (Exception e) {
            DriverLoginResponse response = new DriverLoginResponse();
            response.setMessage("Login failed: " + e.getMessage());
            return response;
        }
    }
    
    public DriverProfileResponse getDriverProfile(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
            .orElseThrow(() -> new RuntimeException("Driver not found"));
        
        return new DriverProfileResponse(
            driver.getId(),
            driver.getName(),
            driver.getEmail(),
            driver.getMobile(),
            driver.getVehicleNumber(),
            driver.getVehicleType(),
            driver.getVehicleModel(),
            driver.getVehicleColor(),
            driver.getLicenseNumber(),
            driver.getTotalRides(),
            driver.getTotalEarnings(),
            driver.getPendingDues(),
            driver.getRating(),
            driver.getIsAvailable()
        );
    }
    
    public ApiResponse updateVehicle(Long driverId, UpdateVehicleRequest request) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            driver.setVehicleNumber(request.getVehicleNumber());
            driver.setVehicleType(request.getVehicleType());
            driver.setVehicleModel(request.getVehicleModel());
            driver.setVehicleColor(request.getVehicleColor());
            
            driverRepository.save(driver);
            
            return new ApiResponse(true, "Vehicle details updated successfully");
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    }
    
    public ApiResponse updateLocation(Long driverId, LocationUpdateRequest request) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            driver.setCurrentLatitude(request.getLatitude());
            driver.setCurrentLongitude(request.getLongitude());
            
            driverRepository.save(driver);
            
            return new ApiResponse(true, "Location updated successfully");
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    }
    
    public ApiResponse toggleAvailability(Long driverId) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            driver.setIsAvailable(!driver.getIsAvailable());
            driverRepository.save(driver);
            
            String status = driver.getIsAvailable() ? "available" : "unavailable";
            return new ApiResponse(true, "Driver is now " + status);
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    }
    
    public List<DriverBasicInfo> getNearbyDrivers(Double latitude, Double longitude, Double radius) {
        List<Driver> drivers = driverRepository.findNearbyDrivers(latitude, longitude, radius);
        
        return drivers.stream().map(driver -> new DriverBasicInfo(
            driver.getId(),
            driver.getName(),
            driver.getMobile(),
            driver.getVehicleNumber(),
            driver.getVehicleType(),
            driver.getVehicleModel(),
            driver.getVehicleColor(),
            driver.getRating(),
            driver.getCurrentLatitude(),
            driver.getCurrentLongitude()
        )).collect(Collectors.toList());
    }
    
    public DriverBasicInfo getDriverBasicInfo(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
            .orElseThrow(() -> new RuntimeException("Driver not found"));
        
        return new DriverBasicInfo(
            driver.getId(),
            driver.getName(),
            driver.getMobile(),
            driver.getVehicleNumber(),
            driver.getVehicleType(),
            driver.getVehicleModel(),
            driver.getVehicleColor(),
            driver.getRating(),
            driver.getCurrentLatitude(),
            driver.getCurrentLongitude()
        );
    }
    
    public ApiResponse setOnRideStatus(Long driverId, Boolean status) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            driver.setIsOnRide(status);
            if (status) {
                driver.setIsAvailable(false);
            }
            driverRepository.save(driver);
            
            return new ApiResponse(true, "Ride status updated");
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    }
    
    public ApiResponse updateEarnings(Long driverId, Double amount, Boolean isCash) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            Double commission = amount * 0.2;
            Double driverProfit = amount - commission;
            
            if (isCash) {
                driver.setPendingDues(driver.getPendingDues() + commission);
                driver.setDueDeadline(LocalDateTime.now().plusHours(24));
            } else {
                driver.setTotalEarnings(driver.getTotalEarnings() + driverProfit);
            }
            
            driver.setTotalRides(driver.getTotalRides() + 1);
            driver.setIsOnRide(false);
            driver.setIsAvailable(true);
            
            driverRepository.save(driver);
            
            return new ApiResponse(true, "Earnings updated successfully", driverProfit);
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    }
    
    public List<DriverAdminDto> getAllDriversForAdmin() {
        return driverRepository.findAll()
                .stream()
                .map(driver -> new DriverAdminDto(
                        driver.getId(),
                        driver.getName(),
                        driver.getEmail(),
                        driver.getVehicleColor(),
                        driver.getVehicleModel(),
                        driver.getVehicleNumber(),
                        driver.getLicenseNumber()
                ))
                .collect(Collectors.toList());
    }
     
    public DriverAdminDto getDriverByIdForAdmin(Long id) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
     
        return new DriverAdminDto(
                driver.getId(),
                driver.getName(),
                driver.getEmail(),
                driver.getVehicleColor(),
                driver.getVehicleModel(),
                driver.getVehicleNumber(),
                driver.getLicenseNumber()
        );
    }

    
    public ApiResponse payDues(Long driverId) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            if (LocalDateTime.now().isAfter(driver.getDueDeadline())) {
                driver.setPendingDues(driver.getPendingDues() * 1.05);
                driver.setPenaltyCount(driver.getPenaltyCount() + 1);
            }
            
            driver.setPendingDues(0.0);
            driver.setDueDeadline(null);
            
            driverRepository.save(driver);
            
            return new ApiResponse(true, "Dues cleared successfully");
        } catch (Exception e) {
            return new ApiResponse(false, "Payment failed: " + e.getMessage());
        }
    }
    public ApiResponse incrementRideCount(Long driverId, Double amount) {
        try {
            Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
            
            Double commission = amount * 0.1;
            Double driverProfit = amount - commission;
            
            driver.setTotalEarnings(driver.getTotalEarnings() + driverProfit);
            
        
            driver.setTotalRides(driver.getTotalRides() + 1);
            driver.setIsOnRide(false);
            driver.setIsAvailable(true);
            
            driverRepository.save(driver);
            
            return new ApiResponse(true, "Earnings updated successfully", driverProfit);
        } catch (Exception e) {
            return new ApiResponse(false, "Update failed: " + e.getMessage());
        }
    } 
}
