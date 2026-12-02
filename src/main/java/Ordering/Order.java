package Ordering;

import java.math.BigDecimal;
import java.util.*;

public class Order {

    private List<OrderItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {

        items.add(item);
    }

//    Grabs total for each item within the items list.
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }
}
