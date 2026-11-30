package com.tushar.shopeasy.order;

import com.tushar.shopeasy.notification.NotificationService;
import com.tushar.shopeasy.payment.PaymentGateway;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OrderService {

    private final NotificationService notificationService;

    private final Map<String, PaymentGateway> gateways;

    private final ObjectProvider<ShoppingCart> cartProvider;

    private final Clock clock;

    public OrderService(ObjectProvider<ShoppingCart> cartProvider, Map<String, PaymentGateway> gateways, NotificationService notificationService, Clock clock) {
        this.cartProvider = cartProvider;
        this.gateways = gateways;
        this.notificationService = notificationService;
        this.clock = clock;
    }

    public void placeOrder(String id, double amount, String method) {
        PaymentGateway paymentGateway = gateways.get(method);

        if (paymentGateway == null) {
            throw new IllegalArgumentException("Unsupported Gateway : " + method);
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        paymentGateway.pay(id, amount);
        System.out.println("Order Placed at " + LocalDateTime.now(clock));
        notificationService.notify(id);
    }

    public void shop(String customer, String... items) {
        ShoppingCart shoppingCart = cartProvider.getObject();
        for (String item : items) {
            shoppingCart.addItem(item);
        }

        System.out.println(customer + " Cart : " + shoppingCart.getItems());

    }
}
