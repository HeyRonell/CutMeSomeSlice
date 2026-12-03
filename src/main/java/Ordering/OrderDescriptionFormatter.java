package Ordering;

public class OrderDescriptionFormatter {

    public String formatItem(OrderItem item) {
        return item.getDescription()
                + "\nPrice: $"
                + item.getPrice().toPlainString();
    }
}
