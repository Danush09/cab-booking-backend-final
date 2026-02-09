package com.cabsystem.driver.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cabsystem.driver.dto.ApiResponse;
import com.cabsystem.driver.dto.DriverAdminDto;
import com.cabsystem.driver.dto.DriverResponse;
import com.cabsystem.driver.model.Driver;
import com.cabsystem.driver.repository.DriverRepository;
import com.cabsystem.driver.service.DriverService;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {
    
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private DriverService driverService;
    
    public DriverController(DriverService driverService) {
    	this.driverService = driverService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DriverResponse> getDriver(@PathVariable Long id) {
        System.out.println("=== GET DRIVER ===");
        System.out.println("Driver ID: " + id);
        
        Optional<Driver> driverOpt = driverRepository.findById(id);
        
        if (!driverOpt.isPresent()) {
            System.out.println("Driver not found");
            return ResponseEntity.notFound().build();
        }
        
        Driver driver = driverOpt.get();
        
        DriverResponse response = new DriverResponse();
        response.setId(driver.getId());
        response.setName(driver.getName());
        response.setEmail(driver.getEmail());
        response.setMobile(driver.getMobile());
        response.setVehicleNumber(driver.getVehicleNumber());
        response.setVehicleType(driver.getVehicleType());
        response.setVehicleModel(driver.getVehicleModel());
        response.setVehicleColor(driver.getVehicleColor());
        response.setLicenseNumber(driver.getLicenseNumber());
        response.setAvailable(true);
        
        System.out.println("Driver: " + driver.getName() + ", Mobile: " + driver.getMobile());
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DriverResponse> updateDriver(@PathVariable Long id, @RequestBody DriverResponse updatedDriver) {
        System.out.println("=== UPDATE DRIVER ===");
        System.out.println("Driver ID: " + id);
        
        Optional<Driver> driverOpt = driverRepository.findById(id);
        
        if (!driverOpt.isPresent()) {
            System.out.println("Driver not found");
            return ResponseEntity.notFound().build();
        }
        
        Driver driver = driverOpt.get();
        
        // Update fields
        if (updatedDriver.getName() != null) {
            driver.setName(updatedDriver.getName());
        }
        if (updatedDriver.getMobile() != null) {
            driver.setMobile(updatedDriver.getMobile());
        }
        if (updatedDriver.getVehicleNumber() != null) {
            driver.setVehicleNumber(updatedDriver.getVehicleNumber());
        }
        if (updatedDriver.getVehicleType() != null) {
            driver.setVehicleType(updatedDriver.getVehicleType());
        }
        if (updatedDriver.getVehicleModel() != null) {
            driver.setVehicleModel(updatedDriver.getVehicleModel());
        }
        if (updatedDriver.getVehicleColor() != null) {
            driver.setVehicleColor(updatedDriver.getVehicleColor());
        }
        
        Driver saved = driverRepository.save(driver);
        System.out.println("Driver updated successfully");
        
        DriverResponse response = new DriverResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setMobile(saved.getMobile());
        response.setVehicleNumber(saved.getVehicleNumber());
        response.setVehicleType(saved.getVehicleType());
        response.setVehicleModel(saved.getVehicleModel());
        response.setVehicleColor(saved.getVehicleColor());
        response.setLicenseNumber(saved.getLicenseNumber());
        response.setAvailable(true);
        
        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/admin/drivers")
    public List<DriverAdminDto> getAllDriversForAdmin() {
        return driverService.getAllDriversForAdmin();
    }
     
    @GetMapping("/admin/drivers/{id}")
    public DriverAdminDto getDriverByIdForAdmin(@PathVariable Long id) {
        return driverService.getDriverByIdForAdmin(id);
    }

    @PostMapping("/{driverId}/increment-rides")
    public ResponseEntity<ApiResponse> incrementRideCount(@PathVariable Long driverId, @RequestParam Double amount){
    	ApiResponse response =driverService.incrementRideCount(driverId, amount);
    	return ResponseEntity.ok(response);
    } 
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Driver Service is running");
    }
}
