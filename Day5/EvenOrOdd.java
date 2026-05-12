package Day5BasicCoreProblems;

import java.util.Scanner;

public class EvenOrOdd {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check even or odd");
		int n=sc.nextInt();
		sc.close();
		if (n<0)
		System.out.println("Enter a positive number");
		if(n%2==0)
			System.out.println(n+" is an even number");
		else
			System.out.println(n+" is odd number  ");
				
	}

}
