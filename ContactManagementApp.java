import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import model.Contact;
import model.ContactManager;
import model.ContactCategory;
import model.SortField;
import model.SortOrder;
import model.ContactFilter;

// ============= Main Demo =============

public class ContactManagementApp {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();

        System.out.println("═══════════════════════════════════════");
        System.out.println("Contact Management System");
        System.out.println("═══════════════════════════════════════\n");

        // Add contacts
        System.out.println("--- Adding Contacts ---\n");
        
        Contact alice = manager.addContact("Alice", "Johnson", 
            "alice.johnson@techcorp.com", "+1-555-0101");
        alice.setCompany("TechCorp");
        alice.setPosition("Senior Developer");
        alice.setCity("San Francisco");
        alice.setCountry("USA");
        alice.setCategory(ContactCategory.WORK);
        alice.setFavorite(true);
        alice.setNotes("Met at developer conference");

        Contact bob = manager.addContact("Bob", "Smith", 
            "bob.smith@email.com", "+1-555-0102");
        bob.setCity("New York");
        bob.setCountry("USA");
        bob.setCategory(ContactCategory.FRIEND);
        bob.setNotes("College friend");

        Contact charlie = manager.addContact("Charlie", "Brown", 
            "charlie@designstudio.com", "+1-555-0103");
        charlie.setCompany("Design Studio");
        charlie.setPosition("Creative Director");
        charlie.setCity("Los Angeles");
        charlie.setCountry("USA");
        charlie.setCategory(ContactCategory.WORK);

        Contact diana = manager.addContact("Diana", "Martinez", 
            "diana.m@techcorp.com", "+1-555-0104");
        diana.setCompany("TechCorp");
        diana.setPosition("Product Manager");
        diana.setCity("San Francisco");
        diana.setCountry("USA");
        diana.setCategory(ContactCategory.WORK);
        diana.setFavorite(true);

        Contact emma = manager.addContact("Emma", "Wilson", 
            "emma.wilson@email.com", "+1-555-0105");
        emma.setCity("Seattle");
        emma.setCountry("USA");
        emma.setCategory(ContactCategory.FAMILY);
        emma.setFavorite(true);
        emma.setNotes("Sister");

        // Display all contacts
        System.out.println("\n--- All Contacts (Sorted by Last Name) ---\n");
        List<Contact> allContacts = manager.sortContacts(
            manager.getAllContacts(), 
            SortField.LAST_NAME, 
            SortOrder.ASCENDING
        );
        allContacts.forEach(System.out::println);

        // Filter by category
        System.out.println("\n--- Work Contacts Only ---\n");
        ContactFilter workFilter = new ContactFilter().withCategory(ContactCategory.WORK);
        List<Contact> workContacts = manager.filterContacts(workFilter);
        workContacts.forEach(System.out::println);

        // Filter by company and sort
        System.out.println("\n--- TechCorp Employees (Sorted by First Name) ---\n");
        ContactFilter techCorpFilter = new ContactFilter().withCompany("TechCorp");
        List<Contact> techCorpContacts = manager.filterContacts(techCorpFilter);
        techCorpContacts = manager.sortContacts(techCorpContacts, 
            SortField.FIRST_NAME, SortOrder.ASCENDING);
        techCorpContacts.forEach(System.out::println);

        // Filter favorites
        System.out.println("\n--- Favorite Contacts ---\n");
        ContactFilter favoritesFilter = new ContactFilter().withFavoritesOnly(true);
        List<Contact> favorites = manager.filterContacts(favoritesFilter);
        favorites.forEach(System.out::println);

        // Search by query
        System.out.println("\n--- Search: 'san francisco' ---\n");
        ContactFilter searchFilter = new ContactFilter().withSearchQuery("san francisco");
        List<Contact> searchResults = manager.filterContacts(searchFilter);
        searchResults.forEach(System.out::println);

        // Complex filter: Work contacts in San Francisco, sorted by last name desc
        System.out.println("\n--- Work Contacts in San Francisco (Desc) ---\n");
        ContactFilter complexFilter = new ContactFilter()
            .withCategory(ContactCategory.WORK)
            .withCity("San Francisco");
        List<Contact> complexResults = manager.filterContacts(complexFilter);
        complexResults = manager.sortContacts(complexResults, 
            SortField.LAST_NAME, SortOrder.DESCENDING);
        complexResults.forEach(System.out::println);

        // View detailed contact
        System.out.println("\n--- Contact Details ---\n");
        Contact detailContact = manager.getContact("C0001");
        if (detailContact != null) {
            System.out.println(detailContact.toDetailedString());
        }

        // Display statistics
        manager.printStatistics();

        // Sort by creation date
        System.out.println("\n--- Recently Added Contacts ---\n");
        List<Contact> recentContacts = manager.sortContacts(
            manager.getAllContacts(),
            SortField.CREATED_DATE,
            SortOrder.DESCENDING
        );
        recentContacts.stream().limit(3).forEach(System.out::println);
    }
}