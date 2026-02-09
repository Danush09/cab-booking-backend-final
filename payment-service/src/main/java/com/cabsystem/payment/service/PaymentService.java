package com.cabsystem.payment.service;
 
import com.cabsystem.payment.dto.PaymentRequest;
import com.cabsystem.payment.dto.PaymentResponse;
import com.cabsystem.payment.model.Payment;
import com.cabsystem.payment.model.PaymentStatus;
import com.cabsystem.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
@Service
public class PaymentService {
 
    @Autowired
    private PaymentRepository paymentRepository;
 
    public PaymentResponse processManualPayment(PaymentRequest request) {
 
        validateCard(request);
 
        String last4 = request.getCardNumber()
                .substring(request.getCardNumber().length() - 4);
 
        Payment payment = new Payment();
        payment.setRideId(request.getRideId());
        payment.setUserId(request.getUserId());
        payment.setDriverId(request.getDriverId());
        payment.setAmount(request.getAmount());
        payment.setCardLast4(last4);
        payment.setPaymentStatus(PaymentStatus.COMPLETED);
 
        Payment savedPayment = paymentRepository.save(payment);
 
        return new PaymentResponse(
                savedPayment.getId(),
                savedPayment.getAmount(),
                savedPayment.getPaymentTime(),
                savedPayment.getPaymentStatus().name()
        );
    }
 
    private void validateCard(PaymentRequest request) {
 
        if (request.getCardNumber() == null || request.getCardNumber().length() != 16) {
            throw new RuntimeException("Invalid card number");
        }
 
        if (request.getCvv() == null || request.getCvv().length() != 3) {
            throw new RuntimeException("Invalid CVV");
        }
 
        if (request.getExpiryDate() == null || !request.getExpiryDate().matches("(0[1-9]|1[0-2])/[0-9]{2}")) {
            throw new RuntimeException("Invalid expiry date");
        }
    }
    
    
    
    public PaymentResponse getPaymentById(Long paymentId) {
    	 
        Payment payment = paymentRepository.findById(paymentId)

                .orElseThrow(() -> new RuntimeException("Payment not found with ID: " + paymentId));
     
        return new PaymentResponse(

                payment.getId(),

                payment.getAmount(),

                payment.getPaymentTime(),

                payment.getPaymentStatus().name()

        );

    }
    
    
    public Double getTotalCommission() {
    	Double total = paymentRepository.getTotalCommission();
    	return total != null ? total: 0.0;
    }
     
}