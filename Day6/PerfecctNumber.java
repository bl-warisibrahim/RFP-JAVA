package Day6PracticeProblems;

import java.util.Scanner;

public class PerfecctNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number : ");
		 int n=sc.nextInt();
		 sc.close();
		 int sum=0;

		 for(int i=1;i<=n/2;i++)
		 {
			 if(n%i==0)
			 {
				 sum+=i;
			 }
			 
		 }
		 if(sum==n)
		System.out.println(+n+" is a Perfect Number ");
		 else {
			 System.out.println(+n+ " is not a Perfect Number");
		 }
		 

	}

}
