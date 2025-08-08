package controller;

import model.Contact;
import view.ContactView;

import java.util.*;

public class ContactController {
    private final List<Contact> contacts = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private final ContactView view = new ContactView();

    public void start() {
        while (true) {
            System.out.println("\n=== Address Book Menu ===");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Edit Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Sort Contacts");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1: addContact(); break;
                case 2: view.showContacts(contacts); break;
                case 3: searchContact(); break;
                case 4: editContact(); break;
                case 5: deleteContact(); break;
                case 6: sortContacts(); break;
                case 0: view.showMessage("Goodbye!"); return;
                default: view.showMessage("Invalid choice. Try again.");
            }
        }
    }

    private void addContact() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        contacts.add(new Contact(name, phone));
        view.showMessage("Contact added.");
    }

    private void searchContact() {
        System.out.print("Enter name or phone to search: ");
        String keyword = scanner.nextLine().toLowerCase();
        List<Contact> results = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword) || c.getPhone().contains(keyword)) {
                results.add(c);
            }
        }
        view.showContacts(results);
    }

    private void editContact() {
        System.out.print("Enter name of contact to edit: ");
        String name = scanner.nextLine().toLowerCase();
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().equals(name)) {
                System.out.print("Enter new name: ");
                c.setName(scanner.nextLine());
                System.out.print("Enter new phone: ");
                c.setPhone(scanner.nextLine());
                view.showMessage("Contact updated.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }

    private void deleteContact() {
        System.out.print("Enter name of contact to delete: ");
        String name = scanner.nextLine().toLowerCase();
        Iterator<Contact> iterator = contacts.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            Contact c = iterator.next();
            if (c.getName().toLowerCase().equals(name)) {
                iterator.remove();
                found = true;
                view.showMessage("Contact deleted.");
                break;
            }
        }
        if (!found) {
            view.showMessage("Contact not found.");
        }
    }

    private void sortContacts() {
        System.out.println("Sort by: 1. Name  2. Phone");
        int option = getIntInput();
        if (option == 1) {
            contacts.sort(Comparator.comparing(Contact::getName));
            view.showMessage("Sorted by name.");
        } else if (option == 2) {
            contacts.sort(Comparator.comparing(Contact::getPhone));
            view.showMessage("Sorted by phone.");
        } else {
            view.showMessage("Invalid sort option.");
        }
    }

    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            scanner.next(); // discard invalid input
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
}
