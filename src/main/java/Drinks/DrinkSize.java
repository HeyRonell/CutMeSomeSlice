package Drinks;

import java.math.BigDecimal;

public enum DrinkSize {

    SMALL(new BigDecimal("2.00")),
    MEDIUM(new BigDecimal("2.50")),
    LARGE(new BigDecimal("3.00"));

    private final BigDecimal Price;

    DrinkSize(BigDecimal Price) {
        this.Price = Price;

    }

    public BigDecimal getPrice() {
        return Price;
    }


}
