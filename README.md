# Java GoF Design Patterns Homework

A small console-based order processing system demonstrating GoF design patterns.

## Design Patterns

### Creational

- **Factory Method** — Creates different types of orders.
- **Builder** — Creates an order with three required values and up to five optional details:
  - Required: price, discount strategy, and order channel.
  - Optional: customer name, delivery address, payment method, gift wrapping, and delivery instructions.
  - Optional fields have defaults, so an order can be built without setting them all.

### Behavioral

- **Strategy** — Provides interchangeable discount algorithms.
- **State** — Changes order behavior according to its lifecycle.
- **Observer** — Notifies registered subscribers when an order's lifecycle status changes. The demo subscribes a console observer and reports the `NEW -> PAID` and `PAID -> SHIPPED` transitions.

### Structural

- **Adapter** — Adapts a legacy email service to the application's `NotificationService` interface.
- **Decorator** — Adds logging to order processing without modifying the original processor.

## Running
### Requirements

- Java 21 JDK
- No separate Maven installation is needed; the Maven Wrapper downloads and runs Maven.

Run with the Maven wrapper:

```sh
./mvnw clean compile exec:java
```

## Patterns Demonstrated

| Pattern | Category |
|---|---|
| Factory Method | Creational |
| Builder | Creational |
| Strategy | Behavioral |
| State | Behavioral |
| Observer | Behavioral |
| Adapter | Structural |
| Decorator | Structural |