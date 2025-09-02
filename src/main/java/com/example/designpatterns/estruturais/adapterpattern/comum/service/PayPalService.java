package com.example.designpatterns.estruturais.adapterpattern.comum.service;

public class PayPalService {

    public void makePayment(String payload) {
        System.out.println("Processing payment through paypal:");
        System.out.println("Payment processed successfully via paypal!");
    }
}
