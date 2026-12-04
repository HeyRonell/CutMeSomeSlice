package Drinks;

public enum Flavors {
    COKE("Coke"),
    DIET_COKE("Diet Coke"),
    LEMON_TIME("Lemon Time"),
    ROOT_BEER("Root Beer"),
    ORANGE_CREAMSICLE("Orange Creamsicle"),
    APPLE_BLOOM("Apple Bloom"),
    STRAWMANGO("StrawMango");

    private final String displayName;

    Flavors(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
