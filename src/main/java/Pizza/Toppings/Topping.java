package Pizza.Toppings;

public enum Topping {

    PEPPERONI(ToppingCategory.MEAT, "Pepperoni"),
    SAUSAGE(ToppingCategory.MEAT, "Sausage"),
    HAM(ToppingCategory.MEAT, "Ham"),
    BACON(ToppingCategory.MEAT, "Bacon"),
    CHICKEN(ToppingCategory.MEAT, "Chicken"),
    MEATBALL(ToppingCategory.MEAT, "Meatball"),

    MOZZARELLA(ToppingCategory.CHEESE, "Mozzarella"),
    PARMESAN(ToppingCategory.CHEESE, "Parmesan"),
    RICOTTA(ToppingCategory.CHEESE, "Ricotta"),
    GOAT_CHEESE(ToppingCategory.CHEESE, "Goat Cheese"),
    BUFFALO(ToppingCategory.CHEESE, "Buffalo"),

    ONIONS(ToppingCategory.REGULAR, "Onions"),
    MUSHROOMS(ToppingCategory.REGULAR, "Mushrooms"),
    BELL_PEPPERS(ToppingCategory.REGULAR, "Bell Peppers"),
    OLIVES(ToppingCategory.REGULAR, "Olives"),
    TOMATOES(ToppingCategory.REGULAR, "Tomatoes"),
    SPINACH(ToppingCategory.REGULAR, "Spinach"),
    BASIL(ToppingCategory.REGULAR, "Basil"),
    PINEAPPLE(ToppingCategory.REGULAR, "Pineapple"),
    ANCHOVIES(ToppingCategory.REGULAR, "Anchovies");

    private final ToppingCategory category;
    private final String displayName;

    Topping(ToppingCategory category, String displayName) {
        this.category = category;
        this.displayName = displayName;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public String getDisplayName() {
        return displayName;
    }
}

