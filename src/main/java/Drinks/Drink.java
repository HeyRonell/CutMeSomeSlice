package Drinks;

import com.CMSS.OrderItem;

import java.math.BigDecimal;

public class Drink implements OrderItem {

    private DrinkSize size;
    private String flavor;

    @Override
    public String getDescription() {
        return "Drink Item taken";

    }

    @Override
    public BigDecimal getPrice() {
        // pricing logic just for drinks
        return BigDecimal.ZERO;
    }
}
