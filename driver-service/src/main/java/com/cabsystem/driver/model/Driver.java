package com.cabsystem.driver.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "drivers")
public class Driver {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    public Driver() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Driver(Long id, String name, String email, String mobile, String password, String vehicleNumber,
			String vehicleType, String vehicleModel, String vehicleColor, String licenseNumber, String licenseExpiry,
			Double currentLatitude, Double currentLongitude, Boolean isAvailable, Boolean isOnRide, Integer totalRides,
			Double totalEarnings, Double pendingDues, LocalDateTime dueDeadline, Integer penaltyCount, Double rating,
			String profileImage, LocalDateTime createdAt, LocalDateTime updatedAt, Boolean isActive) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.password = password;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.vehicleModel = vehicleModel;
		this.vehicleColor = vehicleColor;
		this.licenseNumber = licenseNumber;
		this.licenseExpiry = licenseExpiry;
		this.currentLatitude = currentLatitude;
		this.currentLongitude = currentLongitude;
		this.isAvailable = isAvailable;
		this.isOnRide = isOnRide;
		this.totalRides = totalRides;
		this.totalEarnings = totalEarnings;
		this.pendingDues = pendingDues;
		this.dueDeadline = dueDeadline;
		this.penaltyCount = penaltyCount;
		this.rating = rating;
		this.profileImage = profileImage;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.isActive = isActive;
	}

	@Override
	public String toString() {
		return "Driver [id=" + id + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", password="
				+ password + ", vehicleNumber=" + vehicleNumber + ", vehicleType=" + vehicleType + ", vehicleModel="
				+ vehicleModel + ", vehicleColor=" + vehicleColor + ", licenseNumber=" + licenseNumber
				+ ", licenseExpiry=" + licenseExpiry + ", currentLatitude=" + currentLatitude + ", currentLongitude="
				+ currentLongitude + ", isAvailable=" + isAvailable + ", isOnRide=" + isOnRide + ", totalRides="
				+ totalRides + ", totalEarnings=" + totalEarnings + ", pendingDues=" + pendingDues + ", dueDeadline="
				+ dueDeadline + ", penaltyCount=" + penaltyCount + ", rating=" + rating + ", profileImage="
				+ profileImage + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", isActive=" + isActive
				+ "]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getVehicleModel() {
		return vehicleModel;
	}

	public void setVehicleModel(String vehicleModel) {
		this.vehicleModel = vehicleModel;
	}

	public String getVehicleColor() {
		return vehicleColor;
	}

	public void setVehicleColor(String vehicleColor) {
		this.vehicleColor = vehicleColor;
	}

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}

	public String getLicenseExpiry() {
		return licenseExpiry;
	}

	public void setLicenseExpiry(String licenseExpiry) {
		this.licenseExpiry = licenseExpiry;
	}

	public Double getCurrentLatitude() {
		return currentLatitude;
	}

	public void setCurrentLatitude(Double currentLatitude) {
		this.currentLatitude = currentLatitude;
	}

	public Double getCurrentLongitude() {
		return currentLongitude;
	}

	public void setCurrentLongitude(Double currentLongitude) {
		this.currentLongitude = currentLongitude;
	}

	public Boolean getIsAvailable() {
		return isAvailable;
	}

	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public Boolean getIsOnRide() {
		return isOnRide;
	}

	public void setIsOnRide(Boolean isOnRide) {
		this.isOnRide = isOnRide;
	}

	public Integer getTotalRides() {
		return totalRides;
	}

	public void setTotalRides(Integer totalRides) {
		this.totalRides = totalRides;
	}

	public Double getTotalEarnings() {
		return totalEarnings;
	}

	public void setTotalEarnings(Double totalEarnings) {
		this.totalEarnings = totalEarnings;
	}

	public Double getPendingDues() {
		return pendingDues;
	}

	public void setPendingDues(Double pendingDues) {
		this.pendingDues = pendingDues;
	}

	public LocalDateTime getDueDeadline() {
		return dueDeadline;
	}

	public void setDueDeadline(LocalDateTime dueDeadline) {
		this.dueDeadline = dueDeadline;
	}

	public Integer getPenaltyCount() {
		return penaltyCount;
	}

	public void setPenaltyCount(Integer penaltyCount) {
		this.penaltyCount = penaltyCount;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getProfileImage() {
		return profileImage;
	}

	public void setProfileImage(String profileImage) {
		this.profileImage = profileImage;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	@Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false, unique = true)
    private String mobile;
    
    @Column(nullable = false)
    private String password;
    
    @Column(name = "vehicle_number", nullable = false, unique = true)
    private String vehicleNumber;
    
    @Column(name = "vehicle_type", nullable = false)
    private String vehicleType;
    
    @Column(name = "vehicle_model")
    private String vehicleModel;
    
    @Column(name = "vehicle_color")
    private String vehicleColor;
    
    @Column(name = "license_number", nullable = false, unique = true)
    private String licenseNumber;
    
    @Column(name = "license_expiry")
    private String licenseExpiry;
    
    @Column(name = "current_latitude")
    private Double currentLatitude;
    
    @Column(name = "current_longitude")
    private Double currentLongitude;
    
    @Column(name = "is_available")
    private Boolean isAvailable = true;
    
    @Column(name = "is_on_ride")
    private Boolean isOnRide = false;
    
    @Column(name = "total_rides")
    private Integer totalRides = 0;
    
    @Column(name = "total_earnings")
    private Double totalEarnings = 0.0;
    
    @Column(name = "pending_dues")
    private Double pendingDues = 0.0;
    
    @Column(name = "due_deadline")
    private LocalDateTime dueDeadline;
    
    @Column(name = "penalty_count")
    private Integer penaltyCount = 0;
    
    @Column(name = "rating")
    private Double rating = 5.0;
    
    @Column(name = "profile_image")
    private String profileImage;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
