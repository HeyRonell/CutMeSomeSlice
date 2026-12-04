package Drinks;

import Ordering.OrderItem;

import java.math.BigDecimal;

public class Drink implements OrderItem {

    private final DrinkSize size;
    private final Flavors flavor;

    public Drink(DrinkSize size, Flavors flavor) {

        if(size == null) {
            throw new IllegalArgumentException("Must choose drink size");
        }

        if(flavor == null) {
            throw new IllegalArgumentException("Must choose flavor");
        }

        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public String getDescription() {
        return size.getDisplayName() + " " + flavor.getDisplayName();

    }

    @Override
    public BigDecimal getPrice() {
        return size.getPrice();
    }
}
