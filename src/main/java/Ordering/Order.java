package Ordering;

import java.math.BigDecimal;
import java.util.*;

public class Order {

    private final List<OrderItem> items; //this is so the list cannot be reassigned after made.
    private OrderStatus status =  OrderStatus.OPEN;

    public void cancel() { // this will prevent any attempt to cancel orders that aren't open.
        ensureOrderIsOpen();
        status = OrderStatus.CANCELLED;
    }

    public void complete() {
        ensureOrderIsOpen();
        if (isEmpty()) {
            throw new IllegalStateException(
                    "Cannot complete an empty order."
            );
        }
        status = OrderStatus.COMPLETED;
    }

    private void ensureOrderIsOpen() {
        if (status != OrderStatus.OPEN) {
            throw new IllegalStateException("This order can no longer be modified.");
        }
    }

    public Order() {
        this.items = new ArrayList<>();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void addItem(OrderItem item) {
        ensureOrderIsOpen(); //small check to see if we can add an item

        if (item==null) { //not allowed to add an empty item.
            throw new IllegalArgumentException("Item cannot be null");
        }

        items.add(item);
    }

    public List<OrderItem> getItems() { // so we can pull the items into the formatter
        return new ArrayList<>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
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
