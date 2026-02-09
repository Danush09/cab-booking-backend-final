package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;


public class RideResponse {
    private Long id;
    private Long userId;
    private Long driverId;
    private String pickupAddress;
    private String dropoffAddress;
    private Double pickupLatitude;
    private Double pickupLongitude;
    private Double dropoffLatitude;
    private Double dropoffLongitude;
    private Double distance;
    private Double estimatedFare;
    private Double finalFare;
    private String status;
    private String otp;
    private LocalDateTime requestedAt;
    private LocalDateTime acceptedAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer rating;
    private String review;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getDriverId() {
		return driverId;
	}
	public void setDriverId(Long driverId) {
		this.driverId = driverId;
	}
	public String getPickupAddress() {
		return pickupAddress;
	}
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}
	public String getDropoffAddress() {
		return dropoffAddress;
	}
	public void setDropoffAddress(String dropoffAddress) {
		this.dropoffAddress = dropoffAddress;
	}
	public Double getPickupLatitude() {
		return pickupLatitude;
	}
	public void setPickupLatitude(Double pickupLatitude) {
		this.pickupLatitude = pickupLatitude;
	}
	public Double getPickupLongitude() {
		return pickupLongitude;
	}
	public void setPickupLongitude(Double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}
	public Double getDropoffLatitude() {
		return dropoffLatitude;
	}
	public void setDropoffLatitude(Double dropoffLatitude) {
		this.dropoffLatitude = dropoffLatitude;
	}
	public Double getDropoffLongitude() {
		return dropoffLongitude;
	}
	public void setDropoffLongitude(Double dropoffLongitude) {
		this.dropoffLongitude = dropoffLongitude;
	}
	public Double getDistance() {
		return distance;
	}
	public void setDistance(Double distance) {
		this.distance = distance;
	}
	public Double getEstimatedFare() {
		return estimatedFare;
	}
	public void setEstimatedFare(Double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}
	public Double getFinalFare() {
		return finalFare;
	}
	public void setFinalFare(Double finalFare) {
		this.finalFare = finalFare;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	public LocalDateTime getRequestedAt() {
		return requestedAt;
	}
	public void setRequestedAt(LocalDateTime requestedAt) {
		this.requestedAt = requestedAt;
	}
	public LocalDateTime getAcceptedAt() {
		return acceptedAt;
	}
	public void setAcceptedAt(LocalDateTime acceptedAt) {
		this.acceptedAt = acceptedAt;
	}
	public LocalDateTime getStartedAt() {
		return startedAt;
	}
	public void setStartedAt(LocalDateTime startedAt) {
		this.startedAt = startedAt;
	}
	public LocalDateTime getCompletedAt() {
		return completedAt;
	}
	public void setCompletedAt(LocalDateTime completedAt) {
		this.completedAt = completedAt;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public String getReview() {
		return review;
	}
	public void setReview(String review) {
		this.review = review;
	}
	public RideResponse(Long id, Long userId, Long driverId, String pickupAddress, String dropoffAddress,
			Double pickupLatitude, Double pickupLongitude, Double dropoffLatitude, Double dropoffLongitude,
			Double distance, Double estimatedFare, Double finalFare, String status, String otp,
			LocalDateTime requestedAt, LocalDateTime acceptedAt, LocalDateTime startedAt, LocalDateTime completedAt,
			Integer rating, String review) {
		super();
		this.id = id;
		this.userId = userId;
		this.driverId = driverId;
		this.pickupAddress = pickupAddress;
		this.dropoffAddress = dropoffAddress;
		this.pickupLatitude = pickupLatitude;
		this.pickupLongitude = pickupLongitude;
		this.dropoffLatitude = dropoffLatitude;
		this.dropoffLongitude = dropoffLongitude;
		this.distance = distance;
		this.estimatedFare = estimatedFare;
		this.finalFare = finalFare;
		this.status = status;
		this.otp = otp;
		this.requestedAt = requestedAt;
		this.acceptedAt = acceptedAt;
		this.startedAt = startedAt;
		this.completedAt = completedAt;
		this.rating = rating;
		this.review = review;
	}
	public RideResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "RideResponse [id=" + id + ", userId=" + userId + ", driverId=" + driverId + ", pickupAddress="
				+ pickupAddress + ", dropoffAddress=" + dropoffAddress + ", pickupLatitude=" + pickupLatitude
				+ ", pickupLongitude=" + pickupLongitude + ", dropoffLatitude=" + dropoffLatitude
				+ ", dropoffLongitude=" + dropoffLongitude + ", distance=" + distance + ", estimatedFare="
				+ estimatedFare + ", finalFare=" + finalFare + ", status=" + status + ", otp=" + otp + ", requestedAt="
				+ requestedAt + ", acceptedAt=" + acceptedAt + ", startedAt=" + startedAt + ", completedAt="
				+ completedAt + ", rating=" + rating + ", review=" + review + "]";
	}
    
    
}
