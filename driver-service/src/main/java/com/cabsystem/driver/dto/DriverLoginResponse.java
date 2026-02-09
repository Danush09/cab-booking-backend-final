package com.cabsystem.driver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class DriverLoginResponse {
    private Long driverId;
    private String name;
    private String email;
    private String mobile;
    private String vehicleNumber;
    private String vehicleType;
    private Integer totalRides;
    private Double totalEarnings;
    private String token;
    private String message;
	public Long getDriverId() {
		return driverId;
	}
	public void setDriverId(Long driverId) {
		this.driverId = driverId;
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
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	@Override
	public String toString() {
		return "DriverLoginResponse [driverId=" + driverId + ", name=" + name + ", email=" + email + ", mobile="
				+ mobile + ", vehicleNumber=" + vehicleNumber + ", vehicleType=" + vehicleType + ", totalRides="
				+ totalRides + ", totalEarnings=" + totalEarnings + ", token=" + token + ", message=" + message + "]";
	}
	public DriverLoginResponse(Long driverId, String name, String email, String mobile, String vehicleNumber,
			String vehicleType, Integer totalRides, Double totalEarnings, String token, String message) {
		super();
		this.driverId = driverId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.totalRides = totalRides;
		this.totalEarnings = totalEarnings;
		this.token = token;
		this.message = message;
	}
	public DriverLoginResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
