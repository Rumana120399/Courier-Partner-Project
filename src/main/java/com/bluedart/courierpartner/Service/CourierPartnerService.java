package com.bluedart.courierpartner.Service;

import org.springframework.stereotype.Service;

@Service
public class CourierPartnerService {
    public String transport() {
        String orderId=generateId();
        return "Order Id: "+orderId;
    }
    private String generateId(){
        Double randomValue=Math.random();
        String orderId=randomValue.toString().substring(2).substring(0,5);
        return orderId;
    }
}
