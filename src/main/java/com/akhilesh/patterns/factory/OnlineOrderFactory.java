package com.akhilesh.patterns.factory;

import com.akhilesh.patterns.model.Order;
import com.akhilesh.patterns.strategy.impl.PremiumDiscount;

public class OnlineOrderFactory extends OrderFactory {

    @Override
    public Order createOrder(double price) {
        return Order.builder(price, new PremiumDiscount(), "Online").build();
    }
}