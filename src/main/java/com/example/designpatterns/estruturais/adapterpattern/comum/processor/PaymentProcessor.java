package com.example.designpatterns.estruturais.adapterpattern.comum.processor;

import java.math.BigDecimal;

public interface PaymentProcessor {

    void processPayment(String payload);
}
