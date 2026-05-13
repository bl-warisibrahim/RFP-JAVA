package Day9PracticeProblem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
public class AddressBook {
	
	private ArrayList<Contact> contacts = new ArrayList<>();
	//add contact
	 public void addContact(Scanner sc) {

	        System.out.print("First Name: ");
	        String firstName = sc.nextLine();

	        System.out.print("Last Name: ");
	        String lastName = sc.nextLine();

	        System.out.print("Address: ");
	        String address = sc.nextLine();

	        System.out.print("City: ");
	        String city = sc.nextLine();

	        System.out.print("State: ");
	        String state = sc.nextLine();

	        System.out.print("Zip: ");
	        String zip = sc.nextLine();

	        System.out.print("Phone Number: ");
	        String phone = sc.nextLine();

	        System.out.print("Email: ");
	        String email = sc.nextLine();

	        Contact contact = new Contact(
	                firstName, lastName, address, city,
	                state, zip, phone, email
	        );

	        contacts.add(contact);
	        System.out.println("Contact added successfully");
	    }
	 
	 //edit contact
	 
	 public void editContact(Scanner sc) {

	        System.out.print("Enter First Name to Edit: ");
	        String name = sc.nextLine();

	        for (Contact contact : contacts) {
	            if (contact.getfirstName().equalsIgnoreCase(name)) {

	                System.out.print("New Address: ");
	                String address = sc.nextLine();

	                System.out.print("New City: ");
	                String city = sc.nextLine();

	                System.out.print("New State: ");
	                String state = sc.nextLine();

	                System.out.print("New Zip: ");
	                String zip = sc.nextLine();

	                System.out.print("New Phone: ");
	                String phone = sc.nextLine();

	                System.out.print("New Email: ");
	                String email = sc.nextLine();

	                contact.updateDetails(address, city, state, zip, phone, email);
	                System.out.println("Contact updated successfully");
	                return;
	            }
	        }
	        System.out.println("Contact not found");
	    }
	 //delete contact
	 
	 public void deleteContact(Scanner sc) {

	        System.out.print("Enter First Name to Delete: ");
	        String name = sc.nextLine();

	        Iterator<Contact> iterator = contacts.iterator();
	        while (iterator.hasNext()) {
	            Contact contact = iterator.next();
	            if (contact.getfirstName().equalsIgnoreCase(name)) {
	                iterator.remove();
	                System.out.println("Contact deleted successfully");
	                return;
	            }
	        }
	        System.out.println("Contact not found");
	    }

}
