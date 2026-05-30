package com.example.module1.hw.tutorials1.Bakery.Toppings;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "type.frosting", havingValue = "straw")
public class StraberryFrosting implements Frosting{
    @Override
    public String getFrostingType() {
        return "Straberry Frosting";
    }
}
