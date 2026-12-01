package com.CMSS;

import Drinks.Drink;
import GarlicKnots.GarlicKnots;
import Pizza.Pizza;

import java.math.BigDecimal;

public class PricingService {

    public BigDecimal getPizzaBasePrice(PizzaSize size) {
        return switch(size) {
            case PERSONAL -> new BigDecimal("0.50");
            case MEDIUM -> new BigDecimal("12.00");
            case LARGE -> new BigDecimal("16.50");
        };
    }
}
