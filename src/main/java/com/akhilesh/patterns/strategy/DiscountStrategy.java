package com.akhilesh.patterns.strategy;

public interface DiscountStrategy {
    double applyDiscount(double price);
    String getDiscountType();
}
