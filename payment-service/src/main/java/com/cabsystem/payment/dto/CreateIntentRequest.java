package com.cabsystem.payment.dto;
 
public class CreateIntentRequest {
    private Long rideId;
    private Long userId;
    private Long driverId;
    private Double amount;
    private String currency;     // optional; defaults to inr
    private String receiptEmail; // optional
 
    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
 
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
 
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
 
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
 
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
 
    public String getReceiptEmail() { return receiptEmail; }
    public void setReceiptEmail(String receiptEmail) { this.receiptEmail = receiptEmail; }
}