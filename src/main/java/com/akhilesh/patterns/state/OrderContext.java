package com.akhilesh.patterns.state;

import com.akhilesh.patterns.observer.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class OrderContext {

    private OrderState state;
    private final List<OrderObserver> observers = new ArrayList<>();

    public OrderContext() {
        this.state = new NewState();
    }

    public void next() {
        state.next(this);
    }

    public String getStatus() {
        return state.getStatus();
    }

    public void setState(OrderState state) {
        String previousStatus = this.state.getStatus();
        this.state = state;
        String newStatus = this.state.getStatus();
        if (!previousStatus.equals(newStatus)) {
            for (OrderObserver observer : observers) {
                observer.onStatusChanged(previousStatus, newStatus);
            }
        }
    }

    public void addObserver(OrderObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be null.");
        }
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }
}
