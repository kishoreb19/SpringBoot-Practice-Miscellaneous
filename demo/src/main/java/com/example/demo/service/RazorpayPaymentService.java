package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class RazorpayPaymentService implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Razorpay Payment Service Running...");
    }
}
