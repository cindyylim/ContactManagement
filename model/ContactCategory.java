package model;
public enum ContactCategory {
    PERSONAL("Personal"),
    WORK("Work"),
    FAMILY("Family"),
    FRIEND("Friend"),
    OTHER("Other");

    private final String displayName;

    ContactCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}