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
import com.akhilesh.patterns.state.OrderContext;

public class DesignPatternsApplication {
    public static void main(String[] args) {

        System.out.println("=== ORDER PROCESSING SYSTEM ===");

        demonstrateOrderCreation();
        demonstrateOrderLifecycle();
        demonstrateNotifications();
        demonstrateProcessing();

        System.out.println();
        System.out.println("=== PATTERNS DEMONSTRATED ===");
        System.out.println("Factory Method : Creational");
        System.out.println("Strategy       : Behavioral");
        System.out.println("State          : Behavioral");
        System.out.println("Adapter        : Structural");
        System.out.println("Decorator      : Structural");
    }

    private static void demonstrateOrderCreation() {

        System.out.println();
        System.out.println("--- Factory Method + Strategy ---");

        OrderFactory factory = new OnlineOrderFactory();

        Order order = factory.createOrder(100.00);

        System.out.println("Online order created.");
        System.out.println("Original price: 100.00");
        System.out.println("Final price after discount: "
                + order.calculatePrice());
    }

    private static void demonstrateOrderLifecycle() {

        System.out.println();
        System.out.println("--- State Pattern ---");

        OrderContext orderContext = new OrderContext();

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
    }
}
