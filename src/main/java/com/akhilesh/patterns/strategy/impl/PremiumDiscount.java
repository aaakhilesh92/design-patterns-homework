package com.akhilesh.patterns.strategy.impl;

import com.akhilesh.patterns.strategy.DiscountStrategy;

public class PremiumDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double price) {
        return price * 0.80;
    }

    @Override
    public String getDiscountType() {
        return "Premium";
    }
}
