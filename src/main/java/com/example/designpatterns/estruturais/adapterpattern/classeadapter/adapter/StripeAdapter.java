package com.example.designpatterns.estruturais.adapterpattern.classeadapter.adapter;

import com.example.designpatterns.estruturais.adapterpattern.classeadapter.processor.PaymentProcessor;
import com.example.designpatterns.estruturais.adapterpattern.classeadapter.service.StripeService;

public class StripeAdapter extends StripeService implements PaymentProcessor {

    public StripeAdapter() {
        System.out.println("Adaptando para Stripe");
    }

    @Override
    public void processPayment(String payload) {
        super.makePayment(payload);
    }
}
