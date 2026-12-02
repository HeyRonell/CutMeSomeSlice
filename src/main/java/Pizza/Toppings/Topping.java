package Pizza.Toppings;

public enum Topping {

    PEPPERONI(ToppingCategory.MEAT),
    SAUSAGE(ToppingCategory.MEAT),
    HAM(ToppingCategory.MEAT),
    BACON(ToppingCategory.MEAT),
    CHICKEN(ToppingCategory.MEAT),
    MEATBALL(ToppingCategory.MEAT),

    MOZZARELLA(ToppingCategory.CHEESE),
    PARMESAN(ToppingCategory.CHEESE),
    RICOTTA(ToppingCategory.CHEESE),
    GOAT_CHEESE(ToppingCategory.CHEESE),
    BUFFALO(ToppingCategory.CHEESE),

    ONIONS(ToppingCategory.REGULAR),
    MUSHROOMS(ToppingCategory.REGULAR),
    BELL_PEPPERS(ToppingCategory.REGULAR),
    OLIVES(ToppingCategory.REGULAR),
    TOMATOES(ToppingCategory.REGULAR),
    SPINACH(ToppingCategory.REGULAR),
    BASIL(ToppingCategory.REGULAR),
    PINEAPPLE(ToppingCategory.REGULAR),
    ANCHOVIES(ToppingCategory.REGULAR);

    private final ToppingCategory category;

    Topping(ToppingCategory category) {
        this.category = category;
    }

    public ToppingCategory getCategory() {
        return category;
    }
}

