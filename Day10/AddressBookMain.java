package Day10PracticeProblem;

import java.util.Scanner;

public class AddressBookMain {
	public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);
        AddressBookSystem system = new AddressBookSystem();

        while (true) {
            System.out.println("\n1. Add Address Book");
            System.out.println("2. Add Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> system.addAddressBook(sc);

                case 2, 3, 4 -> {
                    AddressBook book = system.getAddressBook(sc);
                    if (book == null) continue;

                    if (choice == 2) book.addContact(sc);
                    else if (choice == 3) book.editContact(sc);
                    else book.deleteContact(sc);
                }

                case 5 -> {
                    return;
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}
