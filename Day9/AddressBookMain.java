package Day9PracticeProblem;

import java.util.Scanner;

public class AddressBookMain {

	public static void main(String[] args) {
		System.out.println("Welcome to Address Book Program ");
		
		AddressBook addressbook=new AddressBook();
		
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			System.out.println("\n1. Add Contact");
			System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();
            sc.nextLine();
            
            switch(choice) {
            case 1:
            	addressbook.addContact(sc);
                break;
           
		 case 2:
             addressbook.editContact(sc);
             break;

         case 3:
             addressbook.deleteContact(sc);
             break;

         case 4:
             return;
         default:
             System.out.println("Invalid choice");
		  }
		}
		
		

	}

}
