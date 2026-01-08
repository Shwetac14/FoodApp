package com.spring.fooddelivery.config;

import com.spring.fooddelivery.delivery.DeliveryPartner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.spring.fooddelivery.restaurant")
public class AppConfig {

    @Bean
    public DeliveryPartner deliveryPartner() {
        return new DeliveryPartner("FastExpress Delivery");
    }
}
