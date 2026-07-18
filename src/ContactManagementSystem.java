import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagementSystem {

    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    editContact();
                    break;

                case 4:
                    deleteContact();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void addContact() {

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        contacts.add(new Contact(name, phone, email));

        System.out.println("Contact added successfully!");
    }


    public static void viewContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            for (Contact contact : contacts) {
                contact.displayContact();
            }
        }
    }


    public static void editContact() {

        System.out.print("Enter contact name to edit: ");
        String name = scanner.nextLine();

        for (Contact contact : contacts) {

            if (contact.name.equalsIgnoreCase(name)) {

                System.out.print("Enter new phone number: ");
                contact.phoneNumber = scanner.nextLine();

                System.out.print("Enter new email: ");
                contact.email = scanner.nextLine();

                System.out.println("Contact updated successfully!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }


    public static void deleteContact() {

        System.out.print("Enter contact name to delete: ");
        String name = scanner.nextLine();

        for (Contact contact : contacts) {

            if (contact.name.equalsIgnoreCase(name)) {

                contacts.remove(contact);
                System.out.println("Contact deleted successfully!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }
}