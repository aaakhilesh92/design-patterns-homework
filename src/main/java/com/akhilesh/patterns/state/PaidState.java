package com.akhilesh.patterns.state;

public class PaidState implements OrderState {

    @Override
    public void next(OrderContext context) {
        System.out.println("Order shipped.");
        context.setState(new ShippedState());
    }

    @Override
    public String getStatus() {
        return "PAID";
    }
}
