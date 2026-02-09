package com.cabsystem.payment.dto;
 
public class PaymentRequest {
 
    private Long rideId;

    private Long userId;

    private Long driverId;

    private Double amount;
 
    private String cardNumber;

    private String expiryDate;

    private String cvv;
 
    // Getters & Setters

    public Long getRideId() { return rideId; }

    public void setRideId(Long rideId) { this.rideId = rideId; }
 
    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }
 
    public Long getDriverId() { return driverId; }

    public void setDriverId(Long driverId) { this.driverId = driverId; }
 
    public Double getAmount() { return amount; }

    public void setAmount(Double amount) { this.amount = amount; }
 
    public String getCardNumber() { return cardNumber; }

    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
 
    public String getExpiryDate() { return expiryDate; }

    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
 
    public String getCvv() { return cvv; }

    public void setCvv(String cvv) { this.cvv = cvv; }

}

 