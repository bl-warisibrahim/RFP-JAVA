package Day5BasicCoreProblems;


import java.util.Scanner;

public class QuotientRemainder {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n1");
		int n1=sc.nextInt();
		System.out.println("Enter n2");
		int n2=sc.nextInt();
		sc.close();
		System.out.println("Quotient of "+n1+" and "+n2+" is "+(int)(n1/n2));
		System.out.println("Remainder of "+n1+" and "+n2+" is "+(n1%n2));
				
	}
}
