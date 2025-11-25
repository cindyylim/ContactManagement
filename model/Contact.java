package model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Contact {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String company;
    private String position;
    private String address;
    private String city;
    private String country;
    private ContactCategory category;
    private boolean favorite;
    private String notes;
    private LocalDate createdAt;
    private LocalDate lastModified;

    public Contact(String id, String firstName, String lastName, String email, String phone) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.category = ContactCategory.OTHER;
        this.favorite = false;
        this.createdAt = LocalDate.now();
        this.lastModified = LocalDate.now();
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCompany() { return company; }
    public String getPosition() { return position; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getCountry() { return country; }
    public ContactCategory getCategory() { return category; }
    public boolean isFavorite() { return favorite; }
    public String getNotes() { return notes; }
    public LocalDate getCreatedAt() { return createdAt; }
    public LocalDate getLastModified() { return lastModified; }

    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
        updateModifiedDate();
    }
    public void setLastName(String lastName) { 
        this.lastName = lastName; 
        updateModifiedDate();
    }
    public void setEmail(String email) { 
        this.email = email; 
        updateModifiedDate();
    }
    public void setPhone(String phone) { 
        this.phone = phone; 
        updateModifiedDate();
    }
    public void setCompany(String company) { 
        this.company = company; 
        updateModifiedDate();
    }
    public void setPosition(String position) { 
        this.position = position; 
        updateModifiedDate();
    }
    public void setAddress(String address) { 
        this.address = address; 
        updateModifiedDate();
    }
    public void setCity(String city) { 
        this.city = city; 
        updateModifiedDate();
    }
    public void setCountry(String country) { 
        this.country = country; 
        updateModifiedDate();
    }
    public void setCategory(ContactCategory category) { 
        this.category = category; 
        updateModifiedDate();
    }
    public void setFavorite(boolean favorite) { 
        this.favorite = favorite; 
        updateModifiedDate();
    }
    public void setNotes(String notes) { 
        this.notes = notes; 
        updateModifiedDate();
    }

    private void updateModifiedDate() {
        this.lastModified = LocalDate.now();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("ID: %s | %s %s%s\n", 
            id, firstName, lastName, favorite ? " ⭐" : ""));
        sb.append(String.format("  Email: %s | Phone: %s\n", 
            email != null ? email : "N/A", 
            phone != null ? phone : "N/A"));
        if (company != null && !company.isEmpty()) {
            sb.append(String.format("  Company: %s", company));
            if (position != null && !position.isEmpty()) {
                sb.append(String.format(" | Position: %s", position));
            }
            sb.append("\n");
        }
        if (city != null && !city.isEmpty()) {
            sb.append(String.format("  Location: %s", city));
            if (country != null && !country.isEmpty()) {
                sb.append(String.format(", %s", country));
            }
            sb.append("\n");
        }
        sb.append(String.format("  Category: %s | Created: %s", 
            category.getDisplayName(), 
            createdAt.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))));
        return sb.toString();
    }

    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append(String.format("Contact: %s%s\n", getFullName(), favorite ? " ⭐" : ""));
        sb.append("═══════════════════════════════════════\n");
        sb.append(String.format("ID: %s\n", id));
        sb.append(String.format("Email: %s\n", email != null ? email : "N/A"));
        sb.append(String.format("Phone: %s\n", phone != null ? phone : "N/A"));
        
        if (company != null && !company.isEmpty()) {
            sb.append(String.format("Company: %s\n", company));
        }
        if (position != null && !position.isEmpty()) {
            sb.append(String.format("Position: %s\n", position));
        }
        if (address != null && !address.isEmpty()) {
            sb.append(String.format("Address: %s\n", address));
        }
        if (city != null && !city.isEmpty()) {
            sb.append(String.format("City: %s\n", city));
        }
        if (country != null && !country.isEmpty()) {
            sb.append(String.format("Country: %s\n", country));
        }
        
        sb.append(String.format("Category: %s\n", category.getDisplayName()));
        
        if (notes != null && !notes.isEmpty()) {
            sb.append(String.format("Notes: %s\n", notes));
        }
        
        sb.append(String.format("Created: %s\n", 
            createdAt.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))));
        sb.append(String.format("Last Modified: %s\n", 
            lastModified.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))));
        sb.append("═══════════════════════════════════════");
        
        return sb.toString();
    }
}