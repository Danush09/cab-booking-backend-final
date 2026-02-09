package com.cabsystem.driver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class DriverRegistrationRequest {
    private String name;
    private String email;
    private String mobile;
    private String password;
    private String vehicleNumber;
    private String vehicleType;
    private String vehicleModel;
    private String vehicleColor;
    private String licenseNumber;
    private String licenseExpiry;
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
	public DriverRegistrationRequest(String name, String email, String mobile, String password, String vehicleNumber,
			String vehicleType, String vehicleModel, String vehicleColor, String licenseNumber, String licenseExpiry) {
		super();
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
	}
	public DriverRegistrationRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "DriverRegistrationRequest [name=" + name + ", email=" + email + ", mobile=" + mobile + ", password="
				+ password + ", vehicleNumber=" + vehicleNumber + ", vehicleType=" + vehicleType + ", vehicleModel="
				+ vehicleModel + ", vehicleColor=" + vehicleColor + ", licenseNumber=" + licenseNumber
				+ ", licenseExpiry=" + licenseExpiry + "]";
	}
    
    
}
