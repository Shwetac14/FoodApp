package com.spring.fooddelivery.delivery;

public class DeliveryPartner {

    private String deliveryPartnerName;

    public DeliveryPartner(String deliveryPartnerName) {
        this.deliveryPartnerName = deliveryPartnerName;
    }

    public void deliverOrder() {
        System.out.println(deliveryPartnerName + " is delivering the order");
    }
}
