package com.cabsystem.ride.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cabsystem.ride.dto.AcceptRideRequest;
import com.cabsystem.ride.dto.ApiResponse;
import com.cabsystem.ride.dto.CompleteRideRequest;
import com.cabsystem.ride.dto.RideRequest;
import com.cabsystem.ride.dto.RideResponse;
import com.cabsystem.ride.dto.RideReviewRequest;
import com.cabsystem.ride.dto.StartRideRequest;
import com.cabsystem.ride.model.Ride;
import com.cabsystem.ride.model.RideStatus;
import com.cabsystem.ride.repository.RideRepository;

@Service
public class RideService {
    
    @Autowired
    private RideRepository rideRepository;
    @Autowired
    private RestTemplate restTemplate;
    
    public RideResponse requestRide(RideRequest request) {
        Ride ride = new Ride();
        ride.setUserId(request.getUserId());
        ride.setPickupAddress(request.getPickupAddress());
        ride.setDropoffAddress(request.getDropoffAddress());
        ride.setPickupLatitude(request.getPickupLatitude());
        ride.setPickupLongitude(request.getPickupLongitude());
        ride.setDropoffLatitude(request.getDropoffLatitude());
        ride.setDropoffLongitude(request.getDropoffLongitude());
        ride.setEstimatedFare(request.getEstimatedFare());
        ride.setDistance(request.getDistance());
        ride.setStatus(RideStatus.REQUESTED);
        ride.setRequestedAt(LocalDateTime.now());
        
        // CRITICAL: Generate OTP immediately when ride is requested
        String otp = String.format("%06d", new Random().nextInt(999999));
        ride.setOtp(otp);
        
        Ride savedRide = rideRepository.save(ride);
        System.out.println("=== RIDE REQUESTED ===");
        System.out.println("Ride ID: " + savedRide.getId());
        System.out.println("OTP Generated: " + savedRide.getOtp());
        System.out.println("Distance: " + savedRide.getDistance() + " km");
        System.out.println("Fare: ₹" + savedRide.getEstimatedFare());
        
        return convertToResponse(savedRide);
    }
    
    public ApiResponse acceptRide(AcceptRideRequest request) {
        Ride ride = rideRepository.findById(request.getRideId())
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        
        if (!ride.getStatus().equals(RideStatus.REQUESTED)) {
            return new ApiResponse(false, "Ride is not available");
        }
        
        ride.setDriverId(request.getDriverId());
        ride.setStatus(RideStatus.ACCEPTED);
        ride.setAcceptedAt(LocalDateTime.now());
        
        Ride savedRide = rideRepository.save(ride);
        System.out.println("=== RIDE ACCEPTED ===");
        System.out.println("Ride ID: " + savedRide.getId());
        System.out.println("Driver ID: " + savedRide.getDriverId());
        System.out.println("OTP for this ride: " + savedRide.getOtp());
        
        return new ApiResponse(true, "Ride accepted successfully", convertToResponse(savedRide));
    }
    
    public ApiResponse startRide(StartRideRequest request) {
        Ride ride = rideRepository.findById(request.getRideId())
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        
        System.out.println("=== OTP VERIFICATION ===");
        System.out.println("Ride OTP: " + ride.getOtp());
        System.out.println("Entered OTP: " + request.getOtp());
        
        if (!ride.getOtp().equals(request.getOtp())) {
            System.out.println("OTP MISMATCH!");
            return new ApiResponse(false, "Invalid OTP. Please check and try again.");
        }
        
        ride.setStatus(RideStatus.STARTED);
        ride.setStartedAt(LocalDateTime.now());
        
        rideRepository.save(ride);
        System.out.println("=== RIDE STARTED ===");
        System.out.println("Ride ID: " + ride.getId());
        
        return new ApiResponse(true, "Ride started successfully");
    }
    
    public ApiResponse completeRide(CompleteRideRequest request) {
        Ride ride = rideRepository.findById(request.getRideId())
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        
        ride.setStatus(RideStatus.COMPLETED);
        ride.setCompletedAt(LocalDateTime.now());
        ride.setFinalFare(ride.getEstimatedFare());
        
        rideRepository.save(ride);
        System.out.println("=== RIDE COMPLETED ===");
        System.out.println("Ride ID: " + ride.getId());
        System.out.println("Final Fare: ₹" + ride.getFinalFare());
        
        
     // extract userID and driverID from ride
        Long userId = ride.getUserId();
        Long driverId = ride.getDriverId();
        Double amount=ride.getFinalFare();
        
        // Increment user ride information
        
        try {
        	String useUrl= "http://localhost:8081/api/users/" + userId +" /increment-rides";
        	restTemplate.postForObject(useUrl , null , String.class);
        	System.out.println("User "+ userId + " rides incremented");
        } catch(Exception e) {
        	System.err.println(" Failed to increment user rides: "+ e.getMessage());
        }
        
        // Increment driver ride information
 
        try {
        	String driverUrl= "http://localhost:8082/api/drivers/" + driverId +" /increment-rides?amount="+amount;
        	restTemplate.postForObject(driverUrl , null , String.class);
        	System.out.println("driver "+ driverId + " rides incremented");
        } catch(Exception e) {
        	System.err.println(" Failed to increment driver rides: "+ e.getMessage());
        }
        
        
        return new ApiResponse(true, "Ride completed successfully");
    }
    
    public ApiResponse cancelRide(Long rideId, String reason) {
        Ride ride = rideRepository.findById(rideId)
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        
        ride.setStatus(RideStatus.CANCELLED);
        ride.setCancelReason(reason);
        
        rideRepository.save(ride);
        System.out.println("Ride cancelled: ID=" + ride.getId());
        
        return new ApiResponse(true, "Ride cancelled successfully");
    }
    
    public RideResponse getRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId)
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        
        return convertToResponse(ride);
    }
    
    public List<RideResponse> getUserRides(Long userId) {
        List<Ride> rides = rideRepository.findByUserIdOrderByRequestedAtDesc(userId);
        return rides.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    public List<RideResponse> getDriverRides(Long driverId) {
        List<Ride> rides = rideRepository.findByDriverIdOrderByAcceptedAtDesc(driverId);
        return rides.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    public List<RideResponse> getPendingRides() {
        System.out.println("=== FETCHING PENDING RIDES ===");
        List<Ride> rides = rideRepository.findByStatus(RideStatus.REQUESTED);
        System.out.println("Found " + rides.size() + " pending rides");
        
        return rides.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    public ApiResponse submitReview(Long rideId, RideReviewRequest request) {
        Ride ride = rideRepository.findById(rideId)
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        
        ride.setRating(request.getRating());
        ride.setReview(request.getReview());
        
        rideRepository.save(ride);
        
        return new ApiResponse(true, "Review submitted successfully");
    }
    
    private RideResponse convertToResponse(Ride ride) {
        RideResponse response = new RideResponse();
        response.setId(ride.getId());
        response.setUserId(ride.getUserId());
        response.setDriverId(ride.getDriverId());
        response.setPickupAddress(ride.getPickupAddress());
        response.setDropoffAddress(ride.getDropoffAddress());
        response.setPickupLatitude(ride.getPickupLatitude());
        response.setPickupLongitude(ride.getPickupLongitude());
        response.setDropoffLatitude(ride.getDropoffLatitude());
        response.setDropoffLongitude(ride.getDropoffLongitude());
        response.setDistance(ride.getDistance());
        response.setEstimatedFare(ride.getEstimatedFare());
        response.setFinalFare(ride.getFinalFare());
        response.setStatus(ride.getStatus().toString());
        response.setOtp(ride.getOtp()); // CRITICAL: Include OTP in response
        response.setRequestedAt(ride.getRequestedAt());
        response.setAcceptedAt(ride.getAcceptedAt());
        response.setStartedAt(ride.getStartedAt());
        response.setCompletedAt(ride.getCompletedAt());
        response.setRating(ride.getRating());
        response.setReview(ride.getReview());
        
        System.out.println("Converting ride to response - OTP: " + ride.getOtp() + ", Distance: " + ride.getDistance());
        
        return response;
    }
}
