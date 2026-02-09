package com.cabsystem.payment.repository;
 
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cabsystem.payment.model.Payment;
 
public interface PaymentRepository extends JpaRepository<Payment, Long> {
 
    Optional<Payment> findByRideId(Long rideId);
    
    @Query("SELECT SUM(p.amount * 0.2) FROM Payment p WHERE p.paymentStatus = 'COMPLETED'")
    Double getTotalCommission();

}