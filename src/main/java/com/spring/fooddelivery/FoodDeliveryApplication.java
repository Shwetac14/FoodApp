package com.spring.fooddelivery;

import com.spring.fooddelivery.config.AppConfig;
import com.spring.fooddelivery.delivery.DeliveryPartner;
import com.spring.fooddelivery.order.Order;
import com.spring.fooddelivery.restaurant.Restaurant;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class FoodDeliveryApplication {

    public static void main(String[] args) {

        // Load XML context
        ClassPathXmlApplicationContext xmlContext =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Load Java + Component context
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Get beans
        Order order = xmlContext.getBean("order", Order.class);
        Restaurant restaurant = context.getBean(Restaurant.class);
        DeliveryPartner partner = context.getBean(DeliveryPartner.class);

        // Call methods
        order.placeOrder();
        restaurant.orderAccepted();
        partner.deliverOrder();



    }
}
