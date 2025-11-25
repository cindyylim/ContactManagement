package model;
public class ContactFilter {
    private String searchQuery;
    private ContactCategory category;
    private Boolean favoritesOnly;
    private String city;
    private String company;

    public ContactFilter() {
        this.searchQuery = null;
        this.category = null;
        this.favoritesOnly = null;
        this.city = null;
        this.company = null;
    }

    // Builder pattern methods
    public ContactFilter withSearchQuery(String query) {
        this.searchQuery = query;
        return this;
    }

    public ContactFilter withCategory(ContactCategory category) {
        this.category = category;
        return this;
    }

    public ContactFilter withFavoritesOnly(boolean favoritesOnly) {
        this.favoritesOnly = favoritesOnly;
        return this;
    }

    public ContactFilter withCity(String city) {
        this.city = city;
        return this;
    }

    public ContactFilter withCompany(String company) {
        this.company = company;
        return this;
    }

    public boolean matches(Contact contact) {
        // Search query - checks name, email, phone, company
        if (searchQuery != null && !searchQuery.isEmpty()) {
            String query = searchQuery.toLowerCase();
            boolean matchesSearch = 
                contact.getFullName().toLowerCase().contains(query) ||
                (contact.getEmail() != null && contact.getEmail().toLowerCase().contains(query)) ||
                (contact.getPhone() != null && contact.getPhone().toLowerCase().contains(query)) ||
                (contact.getCompany() != null && contact.getCompany().toLowerCase().contains(query));
            
            if (!matchesSearch) return false;
        }

        // Category filter
        if (category != null && contact.getCategory() != category) {
            return false;
        }

        // Favorites filter
        if (favoritesOnly != null && favoritesOnly && !contact.isFavorite()) {
            return false;
        }

        // City filter
        if (city != null && !city.isEmpty()) {
            if (contact.getCity() == null || 
                !contact.getCity().equalsIgnoreCase(city)) {
                return false;
            }
        }

        // Company filter
        if (company != null && !company.isEmpty()) {
            if (contact.getCompany() == null || 
                !contact.getCompany().equalsIgnoreCase(company)) {
                return false;
            }
        }

        return true;
    }
}
