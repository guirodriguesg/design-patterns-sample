package com.example.designpatterns.estruturais.adapterpattern.comum;

import com.example.designpatterns.estruturais.adapterpattern.comum.adapter.PayPalAdapter;
import com.example.designpatterns.estruturais.adapterpattern.comum.adapter.StripeAdapter;
import com.example.designpatterns.estruturais.adapterpattern.comum.processor.PaymentApi;
import com.example.designpatterns.estruturais.adapterpattern.comum.service.PayPalService;
import com.example.designpatterns.estruturais.adapterpattern.comum.service.StripeService;

public class Client {

    public static void main(String[] args) {
        System.out.println("Iniciando pagamento via Paypal...");
        PayPalService payPalService = new PayPalService();
        PayPalAdapter payPalAdapter = new PayPalAdapter(payPalService);
        PaymentApi paymentApi = new PaymentApi(payPalAdapter);
        paymentApi.makePayment("Payload de pagamento via PayPal");
        System.out.println("Finalizando pagamento via Paypal...");

        System.out.println("====================================================================\n");

        System.out.println("Iniciando pagamento via Stripe...");
        StripeService stripeService = new StripeService();
        StripeAdapter stripeAdapter = new StripeAdapter(stripeService);
        paymentApi = new PaymentApi(stripeAdapter);
        paymentApi.makePayment("Payload de pagamento via Stripe");
        System.out.println("Finalizando pagamento via Paypal...");
    }
}
