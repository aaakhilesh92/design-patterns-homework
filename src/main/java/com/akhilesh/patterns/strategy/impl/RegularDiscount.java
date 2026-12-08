package com.akhilesh.patterns.strategy.impl;

import com.akhilesh.patterns.strategy.DiscountStrategy;

public class RegularDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.95;
    }

    @Override
    public String getDiscountType() {
        return "Regular";
    }
}
