package com.spring.fooddelivery.restaurant;

import org.springframework.stereotype.Component;

@Component
public class Restaurant {

    public void showRestaurant() {
        System.out.println("Restaurant: Food Corner");
    }

    public void orderAccepted() {
        System.out.println("Restaurant accepted the order");
    }
}
