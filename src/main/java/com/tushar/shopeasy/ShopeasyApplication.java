package com.tushar.shopeasy;

import com.tushar.shopeasy.config.ExchangeRateService;
import com.tushar.shopeasy.order.OrderService;
import com.tushar.shopeasy.order.RefundService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopeasyApplication implements CommandLineRunner {


	private final OrderService orderService;

	private final RefundService refundService;

	private final ExchangeRateService exchangeRateService;

    public ShopeasyApplication(OrderService orderService, RefundService refundService, ExchangeRateService exchangeRateService) {
        this.orderService = orderService;
        this.refundService = refundService;
        this.exchangeRateService = exchangeRateService;
    }

    public static void main(String[] args) {
		SpringApplication.run(ShopeasyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		orderService.shop("Rahul", "Shoes");
		orderService.shop("Priya", "Watch");
		double amount = exchangeRateService.toInr("USD",5);
		orderService.placeOrder("Razor-1" , amount,"upi");
		orderService.placeOrder("Razor-2" , 5.00,"stripe");
		try {
			orderService.placeOrder("Razor-3" , 50.00,"paypal");
        } catch (IllegalArgumentException e) {
			System.out.println("Order Failed : " + e.getMessage());
		}



		refundService.refund("Strip-1" , 50.00);
	}
}
