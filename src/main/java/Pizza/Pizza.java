package Pizza;

import com.CMSS.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public class Pizza implements OrderItem {

    private PizzaSize size;
    private CrustType crustType;
    private boolean stuffedCrust;

    private List<ToppingSelection> toppings;
    private List<Sauce> sauces;
    private List<Side> sides;

    @Override
    public String getDescription() {

        return "Custom Pizza";
    }

    @Override
    public BigDecimal getPrice() {
        //Pizza pricing logic here
        return BigDecimal.ZERO;
    }

    public BigDecimal getBasePrice() {

        switch (size) {
            case PERSONAL:
                return new BigDecimal("8.50");

            case MEDIUM:
                return new BigDecimal("12.00");

            case LARGE:
                return new BigDecimal("16.50");

            default:
                throw new IllegalStateException("We dont have this pizza size.");

        }
    }


}
