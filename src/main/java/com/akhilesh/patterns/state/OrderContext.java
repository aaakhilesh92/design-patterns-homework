package com.akhilesh.patterns.state;

public class OrderContext {

    private OrderState state;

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
        this.state = state;
    }
}
