package com.CMSS;

import Drinks.Drink;
import GarlicKnots.GarlicKnots;
import Pizza.Pizza;

public class PricingService {

    public double getPrice(OrderItem item) {
        if (item instanceof Pizza) {
            return 8.50;
        }

        if (item instanceof Drink) {
            return 2.00;
        }

        if (item instanceof GarlicKnots) {
            return 1.50;
        }
        return 0.0;
    }
}
