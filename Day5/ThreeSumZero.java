package Day5FunctionalProblems;

import java.util.Scanner;

public class ThreeSumZero {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of elemets in an array");
		int N =sc.nextInt();
		
	     int a[]=new int[N];
	     
	     for(int i=0;i<N;i++)
	     {
	    	 a[i]=sc.nextInt();
	     }
	     sc.close();
	     int c=0;
	     for (int i=0;i<N-2;i++)
	     {
	    	 for(int j=i+1;j<N-1;j++)
	    	 {
	    		 for(int k=j+1;k<N;k++)
	    		 {
	    			 if(a[i]+a[j]+a[k]==0)
	    			 {
	    				 System.out.println(a[i]+" "+a[j]+" "+a[k]);
	    				 c++;
	    			 }
	    			 
	    		 }
	    	 }
	     }
	     System.out.println("Total Triplet "+c);
		
		
		


	}

}
