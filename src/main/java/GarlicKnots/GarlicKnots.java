package GarlicKnots;

import Ordering.OrderItem;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem {

    private final GarlicKnotsSize size;

    public GarlicKnots(GarlicKnotsSize size) {

        if (size == null) {
            throw new IllegalArgumentException(
                    "Please choose a Garlic Knots serving size."
            );
        }

        this.size = size;
    }

    @Override
    public String getDescription() {
        return size.getDisplayName() + " Garlic Knots";
    }

    @Override
    public BigDecimal getPrice() {
        return size.getPrice();
    }
}
