package model;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class ContactManager {
    private Map<String, Contact> contacts;
    private int nextId;

    public ContactManager() {
        this.contacts = new HashMap<>();
        this.nextId = 1;
    }

    public Contact addContact(String firstName, String lastName, String email, String phone) {
        String id = "C" + String.format("%04d", nextId++);
        Contact contact = new Contact(id, firstName, lastName, email, phone);
        contacts.put(id, contact);
        System.out.println("✓ Contact added successfully: " + contact.getFullName());
        return contact;
    }

    public Contact getContact(String id) {
        return contacts.get(id);
    }

    public boolean deleteContact(String id) {
        if (contacts.containsKey(id)) {
            Contact contact = contacts.remove(id);
            System.out.println("✓ Contact deleted: " + contact.getFullName());
            return true;
        }
        System.out.println("✗ Contact not found: " + id);
        return false;
    }

    public boolean updateContact(String id, Contact updatedContact) {
        if (contacts.containsKey(id)) {
            contacts.put(id, updatedContact);
            System.out.println("✓ Contact updated successfully");
            return true;
        }
        System.out.println("✗ Contact not found: " + id);
        return false;
    }

    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts.values());
    }

    // Advanced filtering
    public List<Contact> filterContacts(ContactFilter filter) {
        return contacts.values().stream()
            .filter(filter::matches)
            .collect(Collectors.toList());
    }

    // Advanced sorting
    public List<Contact> sortContacts(List<Contact> contactList, SortField field, SortOrder order) {
        Comparator<Contact> comparator;

        switch (field) {
            case FIRST_NAME:
                comparator = Comparator.comparing(Contact::getFirstName, String.CASE_INSENSITIVE_ORDER);
                break;
            case LAST_NAME:
                comparator = Comparator.comparing(Contact::getLastName, String.CASE_INSENSITIVE_ORDER);
                break;
            case COMPANY:
                comparator = Comparator.comparing(
                    c -> c.getCompany() != null ? c.getCompany() : "",
                    String.CASE_INSENSITIVE_ORDER
                );
                break;
            case CREATED_DATE:
                comparator = Comparator.comparing(Contact::getCreatedAt);
                break;
            case CATEGORY:
                comparator = Comparator.comparing(c -> c.getCategory().getDisplayName());
                break;
            default:
                comparator = Comparator.comparing(Contact::getLastName, String.CASE_INSENSITIVE_ORDER);
        }

        if (order == SortOrder.DESCENDING) {
            comparator = comparator.reversed();
        }

        return contactList.stream()
            .sorted(comparator)
            .collect(Collectors.toList());
    }

    // Statistics
    public Map<ContactCategory, Long> getCategoryStatistics() {
        return contacts.values().stream()
            .collect(Collectors.groupingBy(
                Contact::getCategory,
                Collectors.counting()
            ));
    }

    public int getFavoriteCount() {
        return (int) contacts.values().stream()
            .filter(Contact::isFavorite)
            .count();
    }

    public List<String> getAllCities() {
        return contacts.values().stream()
            .map(Contact::getCity)
            .filter(city -> city != null && !city.isEmpty())
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public List<String> getAllCompanies() {
        return contacts.values().stream()
            .map(Contact::getCompany)
            .filter(company -> company != null && !company.isEmpty())
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public void printStatistics() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("Contact Statistics");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Total Contacts: " + contacts.size());
        System.out.println("Favorites: " + getFavoriteCount());
        
        System.out.println("\nBy Category:");
        Map<ContactCategory, Long> categoryStats = getCategoryStatistics();
        for (ContactCategory category : ContactCategory.values()) {
            long count = categoryStats.getOrDefault(category, 0L);
            System.out.println("  " + category.getDisplayName() + ": " + count);
        }
        
        List<String> cities = getAllCities();
        if (!cities.isEmpty()) {
            System.out.println("\nCities: " + String.join(", ", cities));
        }
        
        List<String> companies = getAllCompanies();
        if (!companies.isEmpty()) {
            System.out.println("Companies: " + String.join(", ", companies));
        }
        System.out.println("═══════════════════════════════════════");
    }
}