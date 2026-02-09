package com.cabsystem.driver.dto;

public class DriverAdminDto {
	
	private Long id;
	private String name;
	private String email;
	
	private String vehicleNumber;
	private String vehicleModel;
	private String vehicleColor;
	private String licenseNumber;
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
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public void setEmail(String email) {
		this.email = email;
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
	public void setLicensePlate(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}
	public DriverAdminDto(Long id, String name, String email,String vehicleNumber, String vehicleModel,
			String vehicleColor, String licenseNumber) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.vehicleNumber = vehicleNumber;
		this.vehicleModel = vehicleModel;
		this.vehicleColor = vehicleColor;
		this.licenseNumber = licenseNumber;
	}
	public DriverAdminDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "DriverAdminDto [id=" + id + ", name=" + name + ", email=" + email + ", vehicleNUmber=" + vehicleNumber
				+ ", vehicleModel=" + vehicleModel + ", vehicleColor=" + vehicleColor + ", licensePlate=" + licenseNumber
				+ "]";
	}
	
	
	
}
