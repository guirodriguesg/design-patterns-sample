package com.example.designpatterns.estruturais.adapterpattern.classeadapter.adapter;

import com.example.designpatterns.estruturais.adapterpattern.classeadapter.processor.PaymentProcessor;
import com.example.designpatterns.estruturais.adapterpattern.classeadapter.service.PayPalService;

public class PayPalAdapter extends PayPalService implements PaymentProcessor {

    public PayPalAdapter() {
        System.out.println("Adaptando para PayPal");
    }

    @Override
    public void processPayment(String payload) {
        super.makePayment(payload);
    }
}
