package Pizza;

import com.CMSS.OrderItem;

import java.math.BigDecimal;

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


}
