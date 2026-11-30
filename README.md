# ShopEasy – Spring Boot Basics

A small Spring Boot console app that simulates an online checkout. I built it to practise core Spring concepts from scratch.

## What it shows
- **Constructor injection** with `final` fields
- **Choosing between beans**: `@Primary` and `@Qualifier`
- **Strategy pattern**: payment gateway picked at runtime from `Map<String, PaymentGateway>` (Razorpay, Stripe, UPI), with no if-else
- **Config-driven beans**: Email or SMS notification chosen by `@ConditionalOnProperty`
- **Bean lifecycle**: `@PostConstruct` loads exchange rates, `@PreDestroy` clears them
- **Scopes**: prototype `ShoppingCart` inside a singleton service, fixed with `ObjectProvider`
- **`@Bean`** for a class I don't own (`java.time.Clock`)

## Tech
Java 17 · Spring Boot · Maven

## Run it
    ./mvnw spring-boot:run

Switch the notification channel without changing code:

    java -jar target/shopeasy-0.0.1-SNAPSHOT.jar --notification.channel=email

## Project structure
    order/         OrderService, RefundService, ShoppingCart
    payment/       PaymentGateway + Razorpay, Stripe, UPI
    notification/  Email / SMS notification
    config/        AppConfig (Clock bean), ExchangeRateService