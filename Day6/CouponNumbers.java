package Day6PracticeProblems;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CouponNumbers {
	
	static int getRandom(int n)
	{
		return (int)(Math.random()*n);
	}
	static int collectCoupons(int n) {
		Set<Integer> coupons=new HashSet<>();
		int count=0;
		while (coupons.size()<n)
		{
			int random=getRandom(n);
			coupons.add(random);
			count++;
			
		}
		return count;
	}
	
	
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		
		int n=sc.nextInt();
		sc.close();
		
		int totalRandomNumbers=collectCoupons(n);
		System.out.println("Total Random Numbers needed : "+totalRandomNumbers);

		
	
	}

}
