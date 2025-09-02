package com.example.designpatterns.estruturais.adapterpattern.comum.adapter;

import com.example.designpatterns.estruturais.adapterpattern.comum.processor.PaymentProcessor;
import com.example.designpatterns.estruturais.adapterpattern.comum.service.StripeService;

public class StripeAdapter implements PaymentProcessor {

    private final StripeService stripeService;

    public StripeAdapter(StripeService stripeService) {
        System.out.println("Adaptando para Stripe");
        this.stripeService = stripeService;
    }

    @Override
    public void processPayment(String payload) {
        stripeService.makePayment(payload);
    }
}
