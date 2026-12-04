package Pizza.BaseOptions;

public enum Side {
    RED_PEPPER("Red Pepper"),
    PARMESAN("Parmesan");



    private final String displayName;

    Side(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
