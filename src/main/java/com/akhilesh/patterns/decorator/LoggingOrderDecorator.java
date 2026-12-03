package com.akhilesh.patterns.decorator;

import com.akhilesh.patterns.model.Order;

public class LoggingOrderDecorator implements OrderProcessor {

    private final OrderProcessor processor;

    public LoggingOrderDecorator(OrderProcessor processor) {
        this.processor = processor;
    }

    @Override
    public void process(Order order) {

        System.out.println("[LOG] Processing started");

        processor.process(order);

        System.out.println("[LOG] Processing finished");
    }
}
