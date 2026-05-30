package com.example.module1.hw.tutorials1.Bakery.Toppings.Bakers;

import com.example.module1.hw.tutorials1.Bakery.Toppings.Frosting;
import com.example.module1.hw.tutorials1.Bakery.Toppings.Syrup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CakeBaker {

    @Autowired
    Frosting frosting;
    @Autowired
    Syrup syrup;

    public void bakecake(){
        System.out.println("Baked cake of "+syrup.getSyrupType()+" flavour with "+frosting.getFrostingType()+" frosting");
    }
}
