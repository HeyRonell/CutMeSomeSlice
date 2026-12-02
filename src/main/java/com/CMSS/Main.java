package com.CMSS;

import Drinks.Drink;
import GarlicKnots.GarlicKnots;
import Ordering.Order;
import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.BaseOptions.Sauce;
import Pizza.BaseOptions.Side;
import Pizza.Pizza;
import Pizza.Toppings.Topping;
import Pizza.Toppings.ToppingSelection;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        //order.addItem(new Pizza());
        //order.addItem(new Drink());
        //order.addItem(new GarlicKnots());

//      Testing to see if pizza stream provides full list of items.
        List<ToppingSelection> toppings = List.of(
                new ToppingSelection(Topping.PEPPERONI, 2),
                new ToppingSelection(Topping.MUSHROOMS, 1),
                new ToppingSelection(Topping.MOZZARELLA, 1)
        );

        List<Sauce> sauces = List.of(
                Sauce.MARINARA,
                Sauce.BBQ
        );

        List<Side> sides = List.of(
                Side.RED_PEPPER,
                Side.PARMESAN
        );

        Pizza pizza = new Pizza(
                PizzaSize.LARGE,
                CrustType.THIN,
                true,
                toppings,
                sauces,
                sides
        );

        System.out.println(pizza.getDescription());
    }
}
