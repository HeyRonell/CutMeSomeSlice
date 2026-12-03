package GarlicKnots;

import Ordering.OrderItem;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem {

    private final KnotsSize size;

    public GarlicKnots(KnotsSize size) {

        if (size == null) {
            throw new IllegalArgumentException(
                    "Please choose a Garlic Knots serving size."
            );
        }

        this.size = size;
    }

    @Override
    public String getDescription() {
        return size.name() + " Knotted up";
    }

    @Override
    public BigDecimal getPrice() {
        return size.getPrice();
    }
}
