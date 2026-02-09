package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class AcceptRideRequest {
    private Long rideId;
    private Long driverId;
	public Long getRideId() {
		return rideId;
	}
	public void setRideId(Long rideId) {
		this.rideId = rideId;
	}
	public Long getDriverId() {
		return driverId;
	}
	public void setDriverId(Long driverId) {
		this.driverId = driverId;
	}
	public AcceptRideRequest(Long rideId, Long driverId) {
		super();
		this.rideId = rideId;
		this.driverId = driverId;
	}
	public AcceptRideRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "AcceptRideRequest [rideId=" + rideId + ", driverId=" + driverId + "]";
	}
    
    
}
