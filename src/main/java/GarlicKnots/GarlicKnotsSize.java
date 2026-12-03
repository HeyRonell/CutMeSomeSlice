package GarlicKnots;

import java.math.BigDecimal;

public enum GarlicKnotsSize {
    SMALL(new BigDecimal("1.50")),
    MEDIUM(new BigDecimal("2.50")),
    LARGE(new BigDecimal("3.50"));

    private final BigDecimal price;

    GarlicKnotsSize(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
