package model;
public enum SortField {
    FIRST_NAME("First Name"),
    LAST_NAME("Last Name"),
    COMPANY("Company"),
    CREATED_DATE("Created Date"),
    CATEGORY("Category");

    private final String displayName;

    SortField(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
