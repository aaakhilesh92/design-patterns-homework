# Java GoF Design Patterns Homework
A small console-based Order Processing System
demonstrating GoF design patterns.

## Design Patterns

### Creational
Factory Method
Creates different types of orders.

### Behavioral
Strategy
Provides interchangeable discount algorithms.

State
Changes order behavior according to its lifecycle.

### Structural
Adapter
Adapts a legacy email service to the application's
NotificationService interface.

Decorator
Adds logging to order processing without modifying
the original processor.

## Running
### Requirements

- Java 21 JDK
- No separate Maven installation is needed; the Maven Wrapper downloads and runs Maven.

Run with the Maven wrapper:

```sh
./mvnw clean compile exec:java
```

## Patterns demonstrated

| Pattern | Category |
|---|---|
| Factory Method | Creational |
| Strategy | Behavioral |
| State | Behavioral |
| Adapter | Structural |
| Decorator | Structural |