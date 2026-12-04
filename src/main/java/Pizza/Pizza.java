package Pizza;

import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.BaseOptions.Sauce;
import Pizza.BaseOptions.Side;
import Pizza.Toppings.ToppingCategory;
import Pizza.Toppings.ToppingSelection;
import Pizza.Toppings.Topping;
import Ordering.OrderItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pizza implements OrderItem {

    private final PizzaSize size;
    private final CrustType crustType;
    private final boolean stuffedCrust;

    private final List<ToppingSelection> toppings;
    private final List<Sauce> sauces;
    private final List<Side> sides;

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
      // a new empty list. Left side is true, right side is false.

    public void addTopping(ToppingSelection selection) {

        if (selection == null) {
            throw new IllegalArgumentException("Please specify a topping");
        }

        boolean alreadyExists = getToppings().stream()
                .anyMatch(existing ->
                        existing.getTopping() == selection.getTopping());
//        .anyMatch allows us to find any existing matches within the selection. If there are, the if statement comes out
//        true and will throw the exception.

        if (alreadyExists) {
            throw new IllegalArgumentException("Topping has already been added.");
        }

        toppings.add(selection);
    }

    public boolean removeTopping(Topping topping) {
        if (topping == null) {
            throw new IllegalArgumentException("Please specify a topping");
        }
        return toppings.removeIf(selection -> selection.getTopping() == topping);
    } //removeIf allows us to remove matching items in the selection.



//    Getters below
//    The getDescription will now append the items pertaining to the pizza customization
//    We also added Stuffed Crust in the if statement to see if the condition is true to append.
//    Our use of Streams here is to collect each topping and provide quantity numbers to any that have
//    more than one.
    @Override
    public String getDescription() {

        StringBuilder description = new StringBuilder(); // making a stringbuilder to print out the lists.

        description.append(size.getDisplayName()) // sizing added to the order list.
                .append(" Pizza\n");

        description.append("Crust: ") // this will check for crust type and add to the list to print
                .append(crustType.getDisplayName())
                .append("\n");

        if (stuffedCrust) { // checking for stuffed crust
            description.append("Stuffed Crust\n");
        }

        // Checking for regular toppings to put in a category.
        String regularToppings = toppings.stream()
                .filter(selection ->
                        selection.getTopping().getCategory() == ToppingCategory.REGULAR)
                .map(selection -> {
                    String name = selection.getTopping().getDisplayName();
                    if (selection.getQuantity() > 1) {
                        name += " x " + selection.getQuantity();
                    }
                    return name;
                })
                .collect(Collectors.joining(", ")); //.joining is to combine them all into one string

        description.append("Regular Toppings: ")
                .append(regularToppings.isEmpty() ? "None" : regularToppings)
                .append("\n"); // if ternary condition is true, print "None" otherwise print all regular toppings.

        //Checking for Premium toppings to put in its own category
        String premiumToppings = toppings.stream()
                .filter(selection ->
                        selection.getTopping().getCategory() != ToppingCategory.REGULAR)
                .map(selection -> {
                    String name = selection.getTopping().getDisplayName();

                    if (selection.getQuantity() > 1) {
                        name += " x " + selection.getQuantity(); //This is to show how many portions if the quantity is more than 1
                    }

                    return name;
                })
                .collect(Collectors.joining(", ")); // collecting all the applicable items.
//      Creating a list of Premium toppings here.
        description.append("Premium Toppings: ")
                .append(premiumToppings.isEmpty() ? "None" : premiumToppings) //Ternary operator checks if there are any Premium toppings
                .append("\n"); // if isEmpty is true, "None" will show. Otherwise, print the toppings the user selects

//        Creating a sauce list below.
        String sauceDescription = sauces.stream()
                .map(Sauce::getDisplayName)// only converting the enum to the name so Lambda logic is not needed here.
                .collect(Collectors.joining(", "));

        description.append("Sauces: ")
                .append(sauceDescription.isEmpty() ? "None" : sauceDescription)
                .append("\n");

//        Creating a sides list below.
        String sideDescription = sides.stream()
                .map(Side::getDisplayName)
                .collect(Collectors.joining(", "));

        description.append("Sides: ")
                .append(sideDescription.isEmpty() ? "None" : sideDescription)
                .append("\n");

        return description.toString();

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


