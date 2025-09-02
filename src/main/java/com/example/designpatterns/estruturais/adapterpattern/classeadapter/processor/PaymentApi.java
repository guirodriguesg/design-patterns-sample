package com.example.designpatterns.estruturais.adapterpattern.classeadapter.processor;

public class PaymentApi {

    private final PaymentProcessor paymentProcessor;

    public PaymentApi(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void makePayment(String payload) {
        paymentProcessor.processPayment(payload);
    }
}
