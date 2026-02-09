package com.cabsystem.payment.dto;
 
import java.time.LocalDateTime;
 
public class PaymentResponse {
 
    private Long paymentId;

    private Double amount;

    private LocalDateTime paymentTime;

    private String paymentStatus;
 
    public PaymentResponse(Long paymentId, Double amount,

                           LocalDateTime paymentTime, String paymentStatus) {

        this.paymentId = paymentId;

        this.amount = amount;

        this.paymentTime = paymentTime;

        this.paymentStatus = paymentStatus;

    }
 
    // Getters

    public Long getPaymentId() { return paymentId; }

    public Double getAmount() { return amount; }

    public LocalDateTime getPaymentTime() { return paymentTime; }

    public String getPaymentStatus() { return paymentStatus; }

}

 