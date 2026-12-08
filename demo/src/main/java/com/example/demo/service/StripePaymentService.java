package com.example.demo.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class StripePaymentService implements PaymentService{
    @Override
    public void pay(){
        System.out.println("Stripe Payment Service Running...");
    }
}
