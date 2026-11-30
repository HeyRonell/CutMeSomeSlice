package com.CMSS;

import java.util.*;

public class Order {

    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public void displayOrder() {
        for (OrderItem item : items) {
            System.out.println(item.getDescription());
        }
    }
}
