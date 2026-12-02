package GarlicKnots;

import Ordering.OrderItem;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem {

    private int quantity;

    @Override
    public String getDescription() {

        return "Knotted up";
    }

    @Override
    public BigDecimal getPrice() {
        //Change this to match Garlic Knots
        return BigDecimal KnotsSize.getPrice();
    }
}
