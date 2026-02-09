package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class DriverInfo {
    private Long id;
    private String name;
    private String mobile;
    private String vehicleNumber;
    private String vehicleType;
    private Double rating;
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
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	public DriverInfo(Long id, String name, String mobile, String vehicleNumber, String vehicleType, Double rating) {
		super();
		this.id = id;
		this.name = name;
		this.mobile = mobile;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.rating = rating;
	}
	public DriverInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "DriverInfo [id=" + id + ", name=" + name + ", mobile=" + mobile + ", vehicleNumber=" + vehicleNumber
				+ ", vehicleType=" + vehicleType + ", rating=" + rating + "]";
	}
    
    
}
