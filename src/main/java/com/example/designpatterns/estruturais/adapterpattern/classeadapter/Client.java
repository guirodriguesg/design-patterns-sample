package com.example.designpatterns.estruturais.adapterpattern.classeadapter;

import com.example.designpatterns.estruturais.adapterpattern.classeadapter.adapter.PayPalAdapter;
import com.example.designpatterns.estruturais.adapterpattern.classeadapter.adapter.StripeAdapter;
import com.example.designpatterns.estruturais.adapterpattern.classeadapter.processor.PaymentApi;
import com.example.designpatterns.estruturais.adapterpattern.classeadapter.service.PayPalService;
import com.example.designpatterns.estruturais.adapterpattern.classeadapter.service.StripeService;

public class Client {

    public static void main(String[] args) {
        System.out.println("Iniciando pagamento via Paypal...");
        PayPalAdapter payPalAdapter = new PayPalAdapter();
        PaymentApi paymentApi = new PaymentApi(payPalAdapter);
        paymentApi.makePayment("Payload de pagamento via PayPal");
        System.out.println("Finalizando pagamento via Paypal...");

        System.out.println("====================================================================\n");

        System.out.println("Iniciando pagamento via Stripe...");
        StripeAdapter stripeAdapter = new StripeAdapter();
        paymentApi = new PaymentApi(stripeAdapter);
        paymentApi.makePayment("Payload de pagamento via Stripe");
        System.out.println("Finalizando pagamento via Paypal...");
    }
}
