package Pizza;

import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.BaseOptions.Sauce;
import Pizza.BaseOptions.Side;
import Pizza.Toppings.ToppingCategory;
import Pizza.Toppings.ToppingSelection;
import Ordering.OrderItem;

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

//    Constructor for Pizza and checking if size and crust type is not null.
    public Pizza(PizzaSize size,
                 CrustType crustType,
                 boolean stuffedCrust,
                 List<ToppingSelection> toppings,
                 List<Sauce> sauces,
                 List<Side> sides) {

        if (size == null) {
            throw new IllegalArgumentException("Please specify a size");
        }

        if (crustType == null) {
            throw new IllegalArgumentException("CrustType must be specified");
        }

        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = stuffedCrust;
        this.toppings = toppings == null ? new ArrayList<>() : new ArrayList<>(toppings);
        this.sauces = sauces == null ? new ArrayList<>() : new ArrayList<>(sauces);
        this.sides = sides == null ? new ArrayList<>() : new ArrayList<>(sides);
    } //IMPORTANT Added Ternary operator ? to check for a list. if returned null, it will make
      // a new empty list.


//    Getters below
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
    public PizzaSize getSize() {
        return size;
    }

    public CrustType getCrustType() {
        return crustType;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

//    Grabbing Lists for the following items.
    public List<ToppingSelection> getToppings() {
        return new ArrayList<>(toppings);
    }

    public List<Sauce> getSauces() {
        return new ArrayList<>(sauces);
    }

    public List<Side> getSides() {
        return new ArrayList<>(sides);
    }

}


