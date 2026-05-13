package Day5BasicCoreProblems;

import java.util.Scanner;

public class FlipCoin {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of flips");

		int flips =sc.nextInt();
		sc.close();
		if(flips<0) {
			System.out.println("please enter a positive number");
		return;
		}
		
		int heads=0;
		int tails=0;
		
		for (int i=0;i<flips;i++)
		{
			if(Math.random()<0.5)
		
				tails++;
			else
				heads++;
		}
		double headPercentage=(heads*100.00)/flips;
		double tailPercentage=(tails*100.00)/flips;
		System.out.println("Head percentage "+headPercentage+"%");
		System.out.println("Tail Percentage "+tailPercentage+"%");
	}
}
