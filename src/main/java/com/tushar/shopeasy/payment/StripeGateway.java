package com.tushar.shopeasy.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("stripeGateway")
public class StripeGateway implements PaymentGateway {
    @Override
    public void pay(String orderId, double amount) {
        System.out.println("Paid " + amount + " for " + orderId + " via Strip");
    }

    @Override
    public void refund(String orderId, double amount) {
        System.out.println("Refund " + amount + " for " + orderId + " via Strip");
    }
}
