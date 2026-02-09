package com.cabsystem.driver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class DriverBasicInfo {
    private Long id;
    private String name;
    private String mobile;
    private String vehicleNumber;
    private String vehicleType;
    private String vehicleModel;
    private String vehicleColor;
    private Double rating;
    private Double currentLatitude;
    private Double currentLongitude;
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
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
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
	@Override
	public String toString() {
		return "DriverBasicInfo [id=" + id + ", name=" + name + ", mobile=" + mobile + ", vehicleNumber="
				+ vehicleNumber + ", vehicleType=" + vehicleType + ", vehicleModel=" + vehicleModel + ", vehicleColor="
				+ vehicleColor + ", rating=" + rating + ", currentLatitude=" + currentLatitude + ", currentLongitude="
				+ currentLongitude + "]";
	}
	public DriverBasicInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DriverBasicInfo(Long id, String name, String mobile, String vehicleNumber, String vehicleType,
			String vehicleModel, String vehicleColor, Double rating, Double currentLatitude, Double currentLongitude) {
		super();
		this.id = id;
		this.name = name;
		this.mobile = mobile;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.vehicleModel = vehicleModel;
		this.vehicleColor = vehicleColor;
		this.rating = rating;
		this.currentLatitude = currentLatitude;
		this.currentLongitude = currentLongitude;
	}
    
    
}
