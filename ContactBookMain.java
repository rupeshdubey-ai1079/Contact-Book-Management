import java.util.*;
import java.util.regex.*;

class Contact {
    private String name;
    private String phone;
    private String email;
    private String address;
    private String category; // Family, Friend, Work, Other
    
    public Contact(String name, String phone, String email, String address, String category) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.category = category;
    }
    
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getCategory() { return category; }
    
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    
    @Override
    public String toString() {
        return String.format("\n👤 Name: %s\n📱 Phone: %s\n📧 Email: %s\n🏠 Address: %s\n🏷️  Category: %s",
                           name, phone, email, address, category);
    }
}

class ContactBook {
    private ArrayList<Contact> contacts;
    private Scanner scanner;
    
    public ContactBook() {
        contacts = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    private boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }
    
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(emailRegex);
        return pattern.matcher(email).matches();
    }
    
    public void addContact() {
        System.out.print("\n👤 Enter Name: ");
        String name = scanner.nextLine();
        
        String phone;
        while (true) {
            System.out.print("📱 Enter Phone (10 digits): ");
            phone = scanner.nextLine();
            if (isValidPhone(phone)) {
                break;
            }
            System.out.println("❌ Invalid phone number! Must be 10 digits.");
        }
        
        String email;
        while (true) {
            System.out.print("📧 Enter Email: ");
            email = scanner.nextLine();
            if (isValidEmail(email)) {
                break;
            }
            System.out.println("❌ Invalid email format!");
        }
        
        System.out.print("🏠 Enter Address: ");
        String address = scanner.nextLine();
        
        System.out.print("🏷️  Enter Category (Family/Friend/Work/Other): ");
        String category = scanner.nextLine();
        
        contacts.add(new Contact(name, phone, email, address, category));
        System.out.println("✓ Contact added successfully!\n");
    }
    
    public void viewAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("\n📭 No contacts available!\n");
            return;
        }
        
        System.out.println("\n========== Contact Book ==========");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println("[" + (i + 1) + "]" + contacts.get(i));
            System.out.println("----------------------------------");
        }
    }
    
    public void searchContact() {
        System.out.print("\n🔍 Enter name or phone to search: ");
        String keyword = scanner.nextLine().toLowerCase();
        
        System.out.println("\n========== Search Results ==========");
        boolean found = false;
        for (Contact contact : contacts) {
            if (contact.getName().toLowerCase().contains(keyword) || 
                contact.getPhone().contains(keyword)) {
                System.out.println(contact);
                System.out.println("----------------------------------");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("❌ No contacts found!\n");
        }
    }
    
    public void updateContact() {
        System.out.print("\n📱 Enter phone number of contact to update: ");
        String phone = scanner.nextLine();
        
        for (Contact contact : contacts) {
            if (contact.getPhone().equals(phone)) {
                System.out.println("\nCurrent Details:" + contact);
                
                System.out.print("\nEnter new name (press Enter to skip): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) contact.setName(name);
                
                System.out.print("Enter new phone (press Enter to skip): ");
                String newPhone = scanner.nextLine();
                if (!newPhone.isEmpty() && isValidPhone(newPhone)) {
                    contact.setPhone(newPhone);
                }
                
                System.out.print("Enter new email (press Enter to skip): ");
                String email = scanner.nextLine();
                if (!email.isEmpty() && isValidEmail(email)) {
                    contact.setEmail(email);
                }
                
                System.out.print("Enter new address (press Enter to skip): ");
                String address = scanner.nextLine();
                if (!address.isEmpty()) contact.setAddress(address);
                
                System.out.println("✓ Contact updated successfully!\n");
                return;
            }
        }
        System.out.println("❌ Contact not found!\n");
    }
    
    public void deleteContact() {
        System.out.print("\n📱 Enter phone number to delete: ");
        String phone = scanner.nextLine();
        
        contacts.removeIf(contact -> contact.getPhone().equals(phone));
        System.out.println("✓ Contact deleted (if existed)!\n");
    }
    
    public void viewByCategory() {
        System.out.print("\n🏷️  Enter category (Family/Friend/Work/Other): ");
        String category = scanner.nextLine();
        
        System.out.println("\n========== " + category + " Contacts ==========");
        boolean found = false;
        for (Contact contact : contacts) {
            if (contact.getCategory().equalsIgnoreCase(category)) {
                System.out.println(contact);
                System.out.println("----------------------------------");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("❌ No contacts in this category!\n");
        }
    }
    
    public void showMenu() {
        while (true) {
            System.out.println("╔════════════════════════════════════╗");
            System.out.println("║      📞 Contact Book Manager       ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println("1. ➕ Add Contact");
            System.out.println("2. 📋 View All Contacts");
            System.out.println("3. 🔍 Search Contact");
            System.out.println("4. ✏️  Update Contact");
            System.out.println("5. 🗑️  Delete Contact");
            System.out.println("6. 🏷️  View by Category");
            System.out.println("7. 🚪 Exit");
            System.out.print("\nChoose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: addContact(); break;
                case 2: viewAllContacts(); break;
                case 3: searchContact(); break;
                case 4: updateContact(); break;
                case 5: deleteContact(); break;
                case 6: viewByCategory(); break;
                case 7:
                    System.out.println("\n👋 Thank you for using Contact Book!");
                    return;
                default:
                    System.out.println("❌ Invalid option!\n");
            }
        }
    }
}

public class ContactBookMain {
    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();
        contactBook.showMenu();
    }
}