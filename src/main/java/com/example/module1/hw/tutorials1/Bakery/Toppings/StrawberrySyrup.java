package com.example.module1.hw.tutorials1.Bakery.Toppings;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "type.syrup", havingValue = "straw")
public class StrawberrySyrup implements Syrup{

    @Override
    public String getSyrupType() {
        return "Strawberry Syrup";
    }
}
