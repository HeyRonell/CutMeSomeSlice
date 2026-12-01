package Pizza;

import Pizza.Toppings.ToppingCategory;
import Pizza.Toppings.ToppingSelection;
import com.CMSS.OrderItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements OrderItem {

    private PizzaSize size;
    private CrustType crustType;
    private boolean stuffedCrust;

    private List<ToppingSelection> toppings;
    private List<Sauce> sauces;
    private List<Side> sides;

    public Pizza(PizzaSize size,
                 CrustType crustType,
                 boolean stuffedCrust,
                 List<ToppingSelection> toppings,
                 List<Sauce> sauces,
                 List<Side> sides) {

        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = stuffedCrust;
        this.toppings = toppings == null ? new ArrayList<>() : new ArrayList<>(toppings);
        this.sauces = sauces == null ? new ArrayList<>() : new ArrayList<>(sauces);
        this.sides = sides == null ? new ArrayList<>() : new ArrayList<>(sides);
    }

    @Override
    public String getDescription() {

        return "Custom Pizza";
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = getBasePrice();

        for ( ToppingSelection selection : toppings) {
            total = total.add(getToppingPrice(selection));
        }
        return total;
    }

    public BigDecimal getBasePrice() {
        return size.getBasePrice();
    }

    private BigDecimal getToppingPrice(ToppingSelection selection) {

        ToppingCategory category = selection.getTopping().getCategory();

        int quantity = selection.getQuantity();

        int extraPortions = Math.max(0, quantity - 1);

        return switch(category) {
            case MEAT -> size.getMeatPrice()
                    .add(size.getExtraMeatPrice()
                            .multiply(BigDecimal.valueOf(extraPortions)));
            case CHEESE -> size.getCheesePrice()
                    .add(size.getExtraCheesePrice()
                            .multiply(BigDecimal.valueOf(extraPortions)));
            case REGULAR -> BigDecimal.ZERO;
        };
    }

}
