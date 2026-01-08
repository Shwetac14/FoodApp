package com.spring.fooddelivery.order;

public class Order {

    private String orderId;

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void placeOrder() {
        System.out.println("Order placed with ID: " + orderId);
    }
}
