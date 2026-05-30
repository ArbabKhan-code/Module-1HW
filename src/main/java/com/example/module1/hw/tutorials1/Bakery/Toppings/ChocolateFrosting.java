package com.example.module1.hw.tutorials1.Bakery.Toppings;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "type.frosting", havingValue = "choco")
public class ChocolateFrosting implements Frosting{

    public String getFrostingType() {
        return "Chocolate";
    }
}
