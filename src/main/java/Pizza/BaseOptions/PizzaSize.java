package Pizza.BaseOptions;

import java.math.BigDecimal;

// Setting up the enum for pizza size values

public enum PizzaSize {
    PERSONAL("Personal",
            new BigDecimal("8.50"),
            new BigDecimal("1.00"),
            new BigDecimal("0.50"),
            new BigDecimal("0.75"),
            new BigDecimal("0.30")
    ),

    MEDIUM("Medium",
            new BigDecimal("12.00"),
            new BigDecimal("2.00"),
            new BigDecimal("1.00"),
            new BigDecimal("1.50"),
            new BigDecimal("0.60")
    ),

    LARGE("Large",
            new BigDecimal("16.50"),
            new BigDecimal("3.00"),
            new BigDecimal("1.50"),
            new BigDecimal("2.25"),
            new BigDecimal("0.90")
    );

//    Making these final so they cant be changed.
//    Also making this in the order of our enums above to match the pricing for each pricing.
    private final String displayName;
    private final BigDecimal basePrice;
    private final BigDecimal meatPrice;
    private final BigDecimal extraMeatPrice;
    private final BigDecimal cheesePrice;
    private final BigDecimal extraCheesePrice;

    PizzaSize(String displayName,
              BigDecimal basePrice,
              BigDecimal meatPrice,
              BigDecimal extraMeatPrice,
              BigDecimal cheesePrice,
              BigDecimal extraCheesePrice
    ) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.meatPrice = meatPrice;
        this.extraMeatPrice = extraMeatPrice;
        this.cheesePrice = cheesePrice;
        this.extraCheesePrice = extraCheesePrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public BigDecimal getMeatPrice() {
        return meatPrice;
    }

    public BigDecimal getExtraMeatPrice() {
        return extraMeatPrice;
    }

    public BigDecimal getCheesePrice() {
        return cheesePrice;
    }

    public BigDecimal getExtraCheesePrice() {
        return extraCheesePrice;
    }
}
