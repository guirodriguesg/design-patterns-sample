package com.example.designpatterns.estruturais.adapterpattern.comum.service;

public class StripeService {

    public void makePayment(String payload) {
        System.out.println("Processing payment through Stripe:");
        System.out.println("Payment processed successfully via Stripe!");
    }
}
