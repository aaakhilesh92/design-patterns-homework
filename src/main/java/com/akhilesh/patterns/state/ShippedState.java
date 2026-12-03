package com.akhilesh.patterns.state;

public class ShippedState implements OrderState {

    @Override
    public void next(OrderContext context) {
        System.out.println("Order is already shipped.");
    }

    @Override
    public String getStatus() {
        return "SHIPPED";
    }
}
