package GarlicKnots;

import java.math.BigDecimal;

public enum KnotsSize {
    SMALL(new BigDecimal("1.50")),
    MEDIUM(new BigDecimal("2.50")),
    LARGE(new BigDecimal("3.50"));

    private final BigDecimal price;

    KnotsSize(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
