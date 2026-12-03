package com.akhilesh.patterns.decorator;

import com.akhilesh.patterns.model.Order;

public class BasicOrderProcessor implements OrderProcessor {

    @Override
    public void process(Order order) {
        System.out.println("Processing order...");
    }
}
