package GarlicKnots;

import java.math.BigDecimal;

public enum GarlicKnotsSize {
    SMALL("Small", new BigDecimal("1.50")),
    MEDIUM("Medium", new BigDecimal("2.50")),
    LARGE("Large", new BigDecimal("3.50"));

    private final String displayName;
    private final BigDecimal price;

    GarlicKnotsSize(String displayName, BigDecimal price) {
        this.displayName = displayName;
        this.price = price;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
