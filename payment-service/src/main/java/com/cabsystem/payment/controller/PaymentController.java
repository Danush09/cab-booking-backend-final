package com.cabsystem.payment.controller;
 
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cabsystem.payment.dto.PaymentRequest;
import com.cabsystem.payment.dto.PaymentResponse;
import com.cabsystem.payment.service.PaymentService;
 
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
 
    @Autowired
    private PaymentService paymentService;
    
 
    @PostMapping("/manual")
    public ResponseEntity<PaymentResponse> makePayment(
            @RequestBody PaymentRequest request) {
 
        PaymentResponse response = paymentService.processManualPayment(request);
        return ResponseEntity.ok(response);
    }
 
    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> getPaymentById(
            @PathVariable Long paymentId) {
 
        PaymentResponse response = paymentService.getPaymentById(paymentId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/admin/commission/total")
    public Double getTotalCommission() {
    	return paymentService.getTotalCommission();
    }

    
    }
