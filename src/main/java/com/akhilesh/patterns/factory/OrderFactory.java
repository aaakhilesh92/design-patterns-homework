package com.akhilesh.patterns.factory;

import com.akhilesh.patterns.model.Order;

public abstract class OrderFactory {
    public abstract Order createOrder(double price);
}
