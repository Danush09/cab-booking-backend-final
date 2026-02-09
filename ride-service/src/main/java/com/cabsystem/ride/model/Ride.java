package com.cabsystem.ride.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "rides")
public class Ride {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String paymentStatus;
    public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public Ride() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Ride(Long id, Long userId, Long driverId, String pickupAddress, String dropoffAddress, Double pickupLatitude,
			Double pickupLongitude, Double dropoffLatitude, Double dropoffLongitude, Double distance,
			Double estimatedFare, Double finalFare, RideStatus status, String otp, LocalDateTime requestedAt,
			LocalDateTime acceptedAt, LocalDateTime startedAt, LocalDateTime completedAt, Integer rating, String review,
			String cancelReason) {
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
		this.cancelReason = cancelReason;
	}

	@Override
	public String toString() {
		return "Ride [id=" + id + ", userId=" + userId + ", driverId=" + driverId + ", pickupAddress=" + pickupAddress
				+ ", dropoffAddress=" + dropoffAddress + ", pickupLatitude=" + pickupLatitude + ", pickupLongitude="
				+ pickupLongitude + ", dropoffLatitude=" + dropoffLatitude + ", dropoffLongitude=" + dropoffLongitude
				+ ", distance=" + distance + ", estimatedFare=" + estimatedFare + ", finalFare=" + finalFare
				+ ", status=" + status + ", otp=" + otp + ", requestedAt=" + requestedAt + ", acceptedAt=" + acceptedAt
				+ ", startedAt=" + startedAt + ", completedAt=" + completedAt + ", rating=" + rating + ", review="
				+ review + ", cancelReason=" + cancelReason + "]";
	}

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

	public RideStatus getStatus() {
		return status;
	}

	public void setStatus(RideStatus status) {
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

	public String getCancelReason() {
		return cancelReason;
	}

	public void setCancelReason(String cancelReason) {
		this.cancelReason = cancelReason;
	}

	@Column(name = "user_id", nullable = false)
    private Long userId;
    
    @Column(name = "driver_id")
    private Long driverId;
    
    @Column(name = "pickup_address", nullable = false, length = 500)
    private String pickupAddress;
    
    @Column(name = "dropoff_address", nullable = false, length = 500)
    private String dropoffAddress;
    
    @Column(name = "pickup_latitude", nullable = false)
    private Double pickupLatitude;
    
    @Column(name = "pickup_longitude", nullable = false)
    private Double pickupLongitude;
    
    @Column(name = "dropoff_latitude", nullable = false)
    private Double dropoffLatitude;
    
    @Column(name = "dropoff_longitude", nullable = false)
    private Double dropoffLongitude;
    
    @Column(name = "distance")
    private Double distance;
    
    @Column(name = "estimated_fare")
    private Double estimatedFare;
    
    @Column(name = "final_fare")
    private Double finalFare;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private RideStatus status;
    
    @Column(name = "otp", length = 6)
    private String otp;
    
    @Column(name = "requested_at")
    private LocalDateTime requestedAt;
    
    @Column(name = "accepted_at")
    private LocalDateTime acceptedAt;
    
    @Column(name = "started_at")
    private LocalDateTime startedAt;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    @Column(name = "rating")
    private Integer rating;
    
    @Column(name = "review", length = 1000)
    private String review;
    
    @Column(name = "cancel_reason", length = 500)
    private String cancelReason;
    
    @PrePersist
    protected void onCreate() {
        if (requestedAt == null) {
            requestedAt = LocalDateTime.now();
        }
    }
}
