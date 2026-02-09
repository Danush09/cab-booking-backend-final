package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class CompleteRideRequest {
    private Long rideId;

	public Long getRideId() {
		return rideId;
	}

	public void setRideId(Long rideId) {
		this.rideId = rideId;
	}

	public CompleteRideRequest(Long rideId) {
		super();
		this.rideId = rideId;
	}

	public CompleteRideRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "CompleteRideRequest [rideId=" + rideId + "]";
	}
    
    
}
