import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;
    String email;
}

public class ContactManager {

    static ArrayList<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Delete Contact");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                Contact c = new Contact();
                System.out.print("Name: ");
                c.name = sc.nextLine();
                System.out.print("Phone: ");
                c.phone = sc.nextLine();
                System.out.print("Email: ");
                c.email = sc.nextLine();
                contacts.add(c);
                System.out.println("Contact added.");

            } else if (choice == 2) {
                for (int i = 0; i < contacts.size(); i++) {
                    Contact c = contacts.get(i);
                    System.out.println((i + 1) + ". " + c.name + " | " + c.phone + " | " + c.email);
                }

            } else if (choice == 3) {
                System.out.print("Enter contact number to delete: ");
                int index = sc.nextInt();
                if (index > 0 && index <= contacts.size()) {
                    contacts.remove(index - 1);
                    System.out.println("Contact deleted.");
                } else {
                    System.out.println("Invalid index.");
                }
            }

        } while (choice != 4);

        sc.close();
    }
}
