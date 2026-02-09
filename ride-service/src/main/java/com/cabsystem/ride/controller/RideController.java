package com.cabsystem.ride.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cabsystem.ride.dto.AcceptRideRequest;
import com.cabsystem.ride.dto.ApiResponse;
import com.cabsystem.ride.dto.CancelRideRequest;
import com.cabsystem.ride.dto.RideRequest;
import com.cabsystem.ride.dto.RideResponse;
import com.cabsystem.ride.dto.RideReviewRequest;
import com.cabsystem.ride.dto.StartRideRequest;
import com.cabsystem.ride.model.Ride;
import com.cabsystem.ride.model.RideStatus;
import com.cabsystem.ride.repository.RideRepository;
import com.cabsystem.ride.service.RideService;

@RestController
@RequestMapping("/api/rides")
public class RideController {
    
    @Autowired
    private RideService rideService;
    @Autowired
    private RideRepository rideRepository;
    
    @PostMapping("/request")
    public ResponseEntity<RideResponse> requestRide(@RequestBody RideRequest request) {
        RideResponse response = rideService.requestRide(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<RideResponse>> getPendingRides() {
        List<RideResponse> rides = rideService.getPendingRides();
        return ResponseEntity.ok(rides);
    }
    
    @PostMapping("/accept")
    public ResponseEntity<ApiResponse> acceptRide(@RequestBody AcceptRideRequest request) {
        ApiResponse response = rideService.acceptRide(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/start")
    public ResponseEntity<ApiResponse> startRide(@RequestBody StartRideRequest request) {
        ApiResponse response = rideService.startRide(request);
        return ResponseEntity.ok(response);
    }
    
//    @PostMapping("/complete")
//    public ResponseEntity<ApiResponse> completeRide(@RequestBody CompleteRideRequest request) {
//        ApiResponse response = rideService.completeRide(request);
//        return ResponseEntity.ok(response);
//    }
    
    

    @PostMapping("/complete")

   public ResponseEntity<?> completeRide(@RequestBody Map<String, Long> request) {
     
        Long rideId = request.get("rideId");
     
        Ride ride = rideRepository.findById(rideId)

                .orElseThrow(() -> new RuntimeException("Ride not found"));
     
        ride.setStatus(RideStatus.COMPLETED);

        ride.setPaymentStatus("PENDING"); // important
     
        rideRepository.save(ride);
     
        return ResponseEntity.ok("Ride completed");

    }
    

    
     
    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse> cancelRide(@PathVariable Long id, @RequestBody CancelRideRequest request) {
        ApiResponse response = rideService.cancelRide(id, request.getReason());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RideResponse> getRide(@PathVariable Long id) {
        RideResponse response = rideService.getRide(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RideResponse>> getUserRides(@PathVariable Long userId) {
        List<RideResponse> rides = rideService.getUserRides(userId);
        return ResponseEntity.ok(rides);
    }
    
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<RideResponse>> getDriverRides(@PathVariable Long driverId) {
        List<RideResponse> rides = rideService.getDriverRides(driverId);
        return ResponseEntity.ok(rides);
    }
    
    @PostMapping("/{id}/review")
    public ResponseEntity<ApiResponse> submitReview(@PathVariable Long id, @RequestBody RideReviewRequest request) {
        ApiResponse response = rideService.submitReview(id, request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/mark-paid")
    public ResponseEntity<?> markRidePaid(@RequestBody Map<String, Long> request) {
     
        try {
     
            Long rideId = request.get("rideId");
     
            if (rideId == null) {
                return ResponseEntity.badRequest().body("Ride ID missing");
            }
     
            Ride ride = rideRepository.findById(rideId)
                    .orElseThrow(() -> new RuntimeException("Ride not found"));
     
            ride.setPaymentStatus("SUCCESS");   // must match DB column
            rideRepository.save(ride);
     
            return ResponseEntity.ok("Payment marked successful");
     
        } catch (Exception e) {
            e.printStackTrace();   // 🔥 THIS WILL SHOW REAL ERROR
            return ResponseEntity.internalServerError().body("Error updating ride");
        }
    }

}
