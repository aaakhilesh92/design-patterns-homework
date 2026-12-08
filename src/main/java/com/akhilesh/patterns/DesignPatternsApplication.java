package com.akhilesh.patterns;

import com.akhilesh.patterns.adapter.EmailNotificationAdapter;
import com.akhilesh.patterns.adapter.LegacyEmailService;
import com.akhilesh.patterns.adapter.NotificationService;
import com.akhilesh.patterns.decorator.BasicOrderProcessor;
import com.akhilesh.patterns.decorator.LoggingOrderDecorator;
import com.akhilesh.patterns.decorator.OrderProcessor;
import com.akhilesh.patterns.factory.OnlineOrderFactory;
import com.akhilesh.patterns.factory.OrderFactory;
import com.akhilesh.patterns.model.Order;
import com.akhilesh.patterns.observer.ConsoleOrderObserver;
import com.akhilesh.patterns.state.OrderContext;
import com.akhilesh.patterns.strategy.impl.PremiumDiscount;

public class DesignPatternsApplication {
    public static void main(String[] args) {

        System.out.println("=== ORDER PROCESSING SYSTEM ===");

        // Demonstrate the use of factory method and strategy patterns for order creation
        demonstrateOrderCreation();
        // Demonstrate the use of builder pattern for creating complex order objects
        demonstrateBuilder();
        // Demonstrate the use of state and observer patterns for managing order lifecycle
        demonstrateOrderLifecycle();
        // Demonstrate the use of adapter pattern for integrating with legacy notification services
        demonstrateNotifications();
        // Demonstrate the use of decorator pattern for enhancing order processing functionality
        demonstrateProcessing();

        System.out.println();
        System.out.println("=== PATTERNS DEMONSTRATED ===");
        System.out.println("Factory Method : Creational");
        System.out.println("Builder        : Creational");
        System.out.println("Strategy       : Behavioral");
        System.out.println("State          : Behavioral");
        System.out.println("Observer       : Behavioral");
        System.out.println("Adapter        : Structural");
        System.out.println("Decorator      : Structural");
    }

    private static void demonstrateOrderCreation() {

        System.out.println();
        System.out.println("--- Factory Method + Strategy ---");

        OrderFactory factory = new OnlineOrderFactory();

        Order order = factory.createOrder(100.00);

        System.out.println("Order created via Channel: " + order.getOrderChannel());
        System.out.println("Original price: " + order.getPrice());
        System.out.println("Final price after discount: " + order.calculatePrice());
    }

    private static void demonstrateBuilder() {
        System.out.println();
        System.out.println("--- Builder Pattern ---");

        Order detailedOrder = Order.builder(100.00, new PremiumDiscount(), "Online")
                .customerName("Alex Morgan")
                .deliveryAddress("42 Pattern Street")
                .paymentMethod("Credit card")
                .giftWrapped(true)
                .deliveryInstructions("Leave at the front desk")
                .build();

        System.out.println("Builder example: " + detailedOrder.getOrderChannel()
                + " order for " + detailedOrder.getCustomerName()
                + ", delivery to " + detailedOrder.getDeliveryAddress()
                + ", payment by " + detailedOrder.getPaymentMethod()
                + ", gift wrapped: " + detailedOrder.isGiftWrapped()
                + ", instructions: " + detailedOrder.getDeliveryInstructions());
    }

    private static void demonstrateOrderLifecycle() {

        System.out.println();
        System.out.println("--- State + Observer Patterns ---");

        OrderContext orderContext = new OrderContext();
        orderContext.addObserver(new ConsoleOrderObserver());
        System.out.println("Observer subscribed to order status changes.");

        System.out.println("Current state: " + orderContext.getStatus());

        orderContext.next();

        System.out.println("Current state: " + orderContext.getStatus());

        orderContext.next();

        System.out.println("Current state: " + orderContext.getStatus());

        // Demonstrate behavior of the final state
        orderContext.next();
    }

    private static void demonstrateNotifications() {

        System.out.println();
        System.out.println("--- Adapter Pattern ---");

        LegacyEmailService legacyEmailService = new LegacyEmailService();

        NotificationService notificationService = new EmailNotificationAdapter(legacyEmailService);

        notificationService.send("Your order has been shipped.");
    }

    private static void demonstrateProcessing() {

        System.out.println();
        System.out.println("--- Decorator Pattern ---");

        OrderProcessor basicProcessor = new BasicOrderProcessor();

        OrderProcessor processor = new LoggingOrderDecorator(basicProcessor);

        // This assumes your OrderProcessor.process()
        // takes an Order parameter.
        OrderFactory factory = new OnlineOrderFactory();
        Order order = factory.createOrder(100.00);

        processor.process(order);
        System.out.println("Order created via Channel: " + order.getOrderChannel());
        System.out.println("Original price: " + order.getPrice());
        System.out.println("Final price after discount: " + order.calculatePrice());
    }
}
