package com.tushar.shopeasy.payment;

import org.springframework.stereotype.Component;

@Component("upi")
public class UpiGateway implements PaymentGateway {
    @Override
    public void pay(String orderId, double amount) {
        System.out.println("Paid " + amount + " for " + orderId + " via UPI");
    }

    @Override
    public void refund(String orderId, double amount) {
        System.out.println("Refund " + amount + " for " + orderId + " via UPI");
    }
}
