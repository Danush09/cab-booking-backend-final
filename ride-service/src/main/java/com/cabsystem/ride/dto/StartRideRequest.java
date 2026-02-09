package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class StartRideRequest {
    private Long rideId;
    private String otp;
	public Long getRideId() {
		return rideId;
	}
	public void setRideId(Long rideId) {
		this.rideId = rideId;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	public StartRideRequest(Long rideId, String otp) {
		super();
		this.rideId = rideId;
		this.otp = otp;
	}
	public StartRideRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "StartRideRequest [rideId=" + rideId + ", otp=" + otp + "]";
	}
    
    
}
