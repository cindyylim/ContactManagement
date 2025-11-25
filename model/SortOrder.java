package model;
public enum SortOrder {
    ASCENDING("Ascending"),
    DESCENDING("Descending");

    private final String displayName;

    SortOrder(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}