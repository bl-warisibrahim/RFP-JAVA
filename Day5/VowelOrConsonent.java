package Day5BasicCoreProblems;

import java.util.Scanner;

public class VowelOrConsonent {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a alphabet to check vowel or consonent");
		char a=sc.next().charAt(0);
		sc.close();
		
		if( a=='a' || a=='A' || a=='e' || a=='E' || a=='i'|| a=='I' || a=='o' || a=='O' || a=='u' || a=='U')
			System.out.println(a+" is "+"Vowel");
		else
			System.out.println(a+" is consonent");
		

	}

}
