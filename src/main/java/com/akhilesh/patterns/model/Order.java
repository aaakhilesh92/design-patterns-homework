package com.akhilesh.patterns.model;

import com.akhilesh.patterns.strategy.DiscountStrategy;

public class Order {

    private final double price;
    private final DiscountStrategy discountStrategy;
    private final String orderChannel;
    private final String customerName;
    private final String deliveryAddress;
    private final String paymentMethod;
    private final boolean giftWrapped;

    private final String deliveryInstructions;

    private Order(Builder builder) {
        this.price = builder.price;
        this.discountStrategy = builder.discountStrategy;
        this.orderChannel = builder.orderChannel;
        this.customerName = builder.customerName;
        this.deliveryAddress = builder.deliveryAddress;
        this.paymentMethod = builder.paymentMethod;
        this.giftWrapped = builder.giftWrapped;
        this.deliveryInstructions = builder.deliveryInstructions;
    }

    public static Builder builder(
            double price, DiscountStrategy discountStrategy, String orderChannel) {
        return new Builder(price, discountStrategy, orderChannel);
    }

    public double calculatePrice() {
        return discountStrategy.applyDiscount(price);
    }

    public String getOrderChannel() {
        return orderChannel;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public boolean isGiftWrapped() {
        return giftWrapped;
    }

    public double getPrice() {
        return price;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public String getDeliveryInstructions() {
        return deliveryInstructions;
    }

    public static class Builder {
        private final double price;
        private final DiscountStrategy discountStrategy;
        private final String orderChannel;
        private String customerName = "Not provided";
        private String deliveryAddress = "Not provided";
        private String paymentMethod = "Not provided";
        private boolean giftWrapped;
        private String deliveryInstructions = "None";

        private Builder(
                double price, DiscountStrategy discountStrategy, String orderChannel) {
            if (!Double.isFinite(price) || price < 0) {
                throw new IllegalArgumentException("Price must be a finite, non-negative value.");
            }
            if (discountStrategy == null) {
                throw new IllegalArgumentException("Discount strategy is required.");
            }
            if (orderChannel == null || orderChannel.isBlank()) {
                throw new IllegalArgumentException("Order channel is required.");
            }

            this.price = price;
            this.discountStrategy = discountStrategy;
            this.orderChannel = orderChannel;
        }

        public Builder customerName(String customerName) {
            this.customerName = requireText(customerName, "Customer name");
            return this;
        }

        public Builder deliveryAddress(String deliveryAddress) {
            this.deliveryAddress = requireText(deliveryAddress, "Delivery address");
            return this;
        }

        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = requireText(paymentMethod, "Payment method");
            return this;
        }

        public Builder giftWrapped(boolean giftWrapped) {
            this.giftWrapped = giftWrapped;
            return this;
        }

        public Builder deliveryInstructions(String deliveryInstructions) {
            this.deliveryInstructions = requireText(deliveryInstructions, "Delivery instructions");
            return this;
        }

        public Order build() {
            return new Order(this);
        }

        private static String requireText(String value, String fieldName) {
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException(fieldName + " cannot be blank.");
            }
            return value;
        }
    }
}
