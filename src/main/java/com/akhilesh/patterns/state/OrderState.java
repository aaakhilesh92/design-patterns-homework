package com.akhilesh.patterns.state;

public interface OrderState {

    void next(OrderContext context);

    String getStatus();
}
