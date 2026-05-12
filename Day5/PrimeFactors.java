package Day5BasicCoreProblems;

import java.util.Scanner;

public class PrimeFactors {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter number");
	int N=sc.nextInt();
	sc.close();
	System.out.println("Prime Factors");
	for (int i = 2; i * i <= N; i++) {
        while (N % i == 0) {
            System.out.print(i + " ");
            N /= i;
        }
    }
	if (N > 1)
        System.out.print(N);
}
}
