package Drinks;

import java.math.BigDecimal;

public enum DrinkSize {

    SMALL("Small", new BigDecimal("2.00")),
    MEDIUM("Medium", new BigDecimal("2.50")),
    LARGE("Large", new BigDecimal("3.00"));

    private final String displayName;
    private final BigDecimal Price;

    DrinkSize(String displayName, BigDecimal Price) {
        this.displayName = displayName;
        this.Price = Price;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getPrice() {
        return Price;
    }


}
