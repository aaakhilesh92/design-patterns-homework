package com.akhilesh.patterns.model;

import com.akhilesh.patterns.strategy.DiscountStrategy;

public class Order {

    private final double price;
    private final DiscountStrategy discountStrategy;

    public Order(double price, DiscountStrategy discountStrategy) {
        this.price = price;
        this.discountStrategy = discountStrategy;
    }

    public double calculatePrice() {
        return discountStrategy.applyDiscount(price);
    }
}
