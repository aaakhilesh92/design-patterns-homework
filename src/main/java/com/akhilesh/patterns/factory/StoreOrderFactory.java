package com.akhilesh.patterns.factory;

import com.akhilesh.patterns.model.Order;
import com.akhilesh.patterns.strategy.impl.RegularDiscount;

public class StoreOrderFactory extends OrderFactory {
    @Override
    public Order createOrder(double price) {
        return Order.builder(price, new RegularDiscount(), "Store").build();
    }
}
