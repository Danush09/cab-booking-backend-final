package com.cabsystem.ride.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class RideRequest {
    private Long userId;
    public Long getUserId() {
		return userId;
	}
	@Override
	public String toString() {
		return "RideRequest [userId=" + userId + ", pickupAddress=" + pickupAddress + ", dropoffAddress="
				+ dropoffAddress + ", pickupLatitude=" + pickupLatitude + ", pickupLongitude=" + pickupLongitude
				+ ", dropoffLatitude=" + dropoffLatitude + ", dropoffLongitude=" + dropoffLongitude + ", estimatedFare="
				+ estimatedFare + ", distance=" + distance + "]";
	}
	public RideRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RideRequest(Long userId, String pickupAddress, String dropoffAddress, Double pickupLatitude,
			Double pickupLongitude, Double dropoffLatitude, Double dropoffLongitude, Double estimatedFare,
			Double distance) {
		super();
		this.userId = userId;
		this.pickupAddress = pickupAddress;
		this.dropoffAddress = dropoffAddress;
		this.pickupLatitude = pickupLatitude;
		this.pickupLongitude = pickupLongitude;
		this.dropoffLatitude = dropoffLatitude;
		this.dropoffLongitude = dropoffLongitude;
		this.estimatedFare = estimatedFare;
		this.distance = distance;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getPickupAddress() {
		return pickupAddress;
	}
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}
	public String getDropoffAddress() {
		return dropoffAddress;
	}
	public void setDropoffAddress(String dropoffAddress) {
		this.dropoffAddress = dropoffAddress;
	}
	public Double getPickupLatitude() {
		return pickupLatitude;
	}
	public void setPickupLatitude(Double pickupLatitude) {
		this.pickupLatitude = pickupLatitude;
	}
	public Double getPickupLongitude() {
		return pickupLongitude;
	}
	public void setPickupLongitude(Double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}
	public Double getDropoffLatitude() {
		return dropoffLatitude;
	}
	public void setDropoffLatitude(Double dropoffLatitude) {
		this.dropoffLatitude = dropoffLatitude;
	}
	public Double getDropoffLongitude() {
		return dropoffLongitude;
	}
	public void setDropoffLongitude(Double dropoffLongitude) {
		this.dropoffLongitude = dropoffLongitude;
	}
	public Double getEstimatedFare() {
		return estimatedFare;
	}
	public void setEstimatedFare(Double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}
	public Double getDistance() {
		return distance;
	}
	public void setDistance(Double distance) {
		this.distance = distance;
	}
	private String pickupAddress;
    private String dropoffAddress;
    private Double pickupLatitude;
    private Double pickupLongitude;
    private Double dropoffLatitude;
    private Double dropoffLongitude;
    private Double estimatedFare;
    private Double distance;
}
