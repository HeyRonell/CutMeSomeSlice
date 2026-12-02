package Pizza.Toppings;

public class ToppingSelection {

    private Topping topping;
    private int quantity;

    // receives the topping and the amount of portions
    public ToppingSelection(Topping topping, int quantity) {

        if(topping == null) {
            throw new IllegalArgumentException("Topping cannot be null");
        }

        if ( quantity < 1) { //this is to ensure the customer places one topping if called.
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }

        this.topping = topping; // placed in the objects field
        this.quantity = quantity; // stores the quantity
    }

    public Topping getTopping() {
        return topping;
    }

    public int getQuantity() {
        return quantity;
    }
}
