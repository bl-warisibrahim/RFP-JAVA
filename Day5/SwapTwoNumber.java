package Day5BasicCoreProblems;

import java.util.Scanner;

public class SwapTwoNumber {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter First Number");
		int n1=sc.nextInt();
		System.out.println("Enter second Number");
		int n2=sc.nextInt();
		sc.close();

		System.out.println("Numbers before swap");
		System.out.println(n1 +" "+n2);
		int swap=n1;	
		n1=n2;
		n2=swap;
		System.out.println("Numbers after swap");
		System.out.println(n1+" "+n2);
	}

}
