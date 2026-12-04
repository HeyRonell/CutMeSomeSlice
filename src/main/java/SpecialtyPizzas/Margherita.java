package SpecialtyPizzas;


import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.BaseOptions.Sauce;
import Pizza.BaseOptions.Side;
import Pizza.Pizza;
import Pizza.Toppings.Topping;
import Pizza.Toppings.ToppingSelection;

import java.util.List;

// Extending our Pizza class to inherit the fields
public class Margherita extends Pizza {

    public Margherita(PizzaSize size, CrustType crustType,
                      boolean stuffedCrust, List<ToppingSelection> toppings,
                      List<Sauce> sauces, List<Side> sides) {
//        Calling the parent class constructor
        super(
                size,
                crustType,
                stuffedCrust,
                toppings,
                sauces,
                sides);
    }

    public static List<ToppingSelection> defaultToppings() {
        //        List.of() allows us to create a default topping selection.
        return List.of(
                new ToppingSelection(Topping.MOZZARELLA, 1),
                new ToppingSelection(Topping.TOMATOES, 1),
                new ToppingSelection(Topping.BASIL, 1)
        );
    }
}
