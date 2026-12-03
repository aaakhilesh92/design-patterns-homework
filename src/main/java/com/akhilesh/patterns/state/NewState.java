package com.akhilesh.patterns.state;

public class NewState implements OrderState {

    @Override
    public void next(OrderContext context) {
        System.out.println("Order paid.");
        context.setState(new PaidState());
    }

    @Override
    public String getStatus() {
        return "NEW";
    }
}