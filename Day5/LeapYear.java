package Day5BasicCoreProblems;

import java.util.Scanner;

public class LeapYear {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        sc.close();
        if (year < 1000 || year > 9999) {
            System.out.println("Enter a 4 digit year.");
            return;
        }
        
        boolean isLeap=((year%4==0 && year%100!=0)||(year%4==0));
        
        if(isLeap)
        	System.out.println(year+" is Leap Year");
        else
        	System.out.println(year+" is not a leap year");
     
	}

}
