package com.example.designpatterns.estruturais.adapterpattern.comum.adapter;

import com.example.designpatterns.estruturais.adapterpattern.comum.processor.PaymentProcessor;
import com.example.designpatterns.estruturais.adapterpattern.comum.service.PayPalService;

public class PayPalAdapter implements PaymentProcessor {

    private final PayPalService payPalService;

    public PayPalAdapter(PayPalService payPalService) {
        System.out.println("Adaptando para PayPal");
        this.payPalService = payPalService;
    }

    @Override
    public void processPayment(String payload) {
        payPalService.makePayment(payload);
    }
}
