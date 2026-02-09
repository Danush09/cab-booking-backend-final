package com.cabsystem.driver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class DriverProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private String vehicleNumber;
    private String vehicleType;
    private String vehicleModel;
    private String vehicleColor;
    private String licenseNumber;
    private Integer totalRides;
    private Double totalEarnings;
    private Double pendingDues;
    private Double rating;
    private Boolean isAvailable;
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
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	public Boolean getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public DriverProfileResponse(Long id, String name, String email, String mobile, String vehicleNumber,
			String vehicleType, String vehicleModel, String vehicleColor, String licenseNumber, Integer totalRides,
			Double totalEarnings, Double pendingDues, Double rating, Boolean isAvailable) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.vehicleModel = vehicleModel;
		this.vehicleColor = vehicleColor;
		this.licenseNumber = licenseNumber;
		this.totalRides = totalRides;
		this.totalEarnings = totalEarnings;
		this.pendingDues = pendingDues;
		this.rating = rating;
		this.isAvailable = isAvailable;
	}
	public DriverProfileResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "DriverProfileResponse [id=" + id + ", name=" + name + ", email=" + email + ", mobile=" + mobile
				+ ", vehicleNumber=" + vehicleNumber + ", vehicleType=" + vehicleType + ", vehicleModel=" + vehicleModel
				+ ", vehicleColor=" + vehicleColor + ", licenseNumber=" + licenseNumber + ", totalRides=" + totalRides
				+ ", totalEarnings=" + totalEarnings + ", pendingDues=" + pendingDues + ", rating=" + rating
				+ ", isAvailable=" + isAvailable + "]";
	}
    
    
}
