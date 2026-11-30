package com.CMSS;

import Pizza.Pizza;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem(new Pizza());
        order.addItem(new Drink());
        order.addItem(new GarlicKnots());


    }
}
