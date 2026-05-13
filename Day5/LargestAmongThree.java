package Day5BasicCoreProblems;


import java.util.Scanner;

public class LargestAmongThree {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Number");
		int n1=sc.nextInt();
		System.out.println("Enter second Number");
		int n2=sc.nextInt();
		System.out.println("Enter Third Number");
		int n3=sc.nextInt();
		sc.close();
		if((n1>n2) && (n1>n3))
				System.out.println(n1+" is the largest amoung "+n1+" "+n2+" "+n3);
		else if((n2>n1)&&(n2>n3))
			System.out.println(n2+" is the largest amoung "+n1+" "+n2+" "+n3);
		else 
			System.out.println(n3+" is the largest amoung "+n1+" "+n2+" "+n3);
	}

}
