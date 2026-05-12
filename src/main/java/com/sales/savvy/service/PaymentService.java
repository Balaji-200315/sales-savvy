package com.sales.savvy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sales.savvy.entity.Payment;
import com.sales.savvy.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Process Payment
    public Payment processPayment(Payment payment) {

        // Temporary payment success
        payment.setPaymentStatus("SUCCESS");

        return paymentRepository.save(payment);
    }
}