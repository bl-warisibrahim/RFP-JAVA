package Day10PracticeProblem;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


	public class AddressBookSystem {

	    private final Map<String, AddressBook> addressBooks = new HashMap<>();

	    public void addAddressBook(Scanner sc) {

	        System.out.print("Enter Address Book Name: ");
	        String name = sc.nextLine();

	        if (addressBooks.containsKey(name)) {
	            System.out.println("Address Book already exists");
	            return;
	        }

	        addressBooks.put(name, new AddressBook());
	        System.out.println("Address Book created successfully");
	    }

	    public AddressBook getAddressBook(Scanner sc) {

	        System.out.print("Enter Address Book Name: ");
	        String name = sc.nextLine();

	        AddressBook book = addressBooks.get(name);

	        if (book == null)
	            System.out.println("Address Book not found");

	        return book;
	    }


}
