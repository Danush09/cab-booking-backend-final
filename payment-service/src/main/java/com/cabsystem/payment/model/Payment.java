package com.cabsystem.payment.model;
 
import jakarta.persistence.*;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "payments")
public class Payment {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private Long rideId;
    private Long userId;
    private Long driverId;
 
    private Double amount;
 
    private LocalDateTime paymentTime;
 
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
 
    private String cardLast4;
 
    @PrePersist
    protected void onCreate() {
        paymentTime = LocalDateTime.now();
    }
 
    // Getters and Setters
    public Long getId() { return id; }
 
    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
 
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
 
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
 
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
 
    public LocalDateTime getPaymentTime() { return paymentTime; }
 
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }
 
    public String getCardLast4() { return cardLast4; }
    public void setCardLast4(String cardLast4) { this.cardLast4 = cardLast4; }
}