package Day6PracticeProblems;

import java.util.Scanner;

public class StopWatch {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Press ENTER to start");
	        sc.nextLine();
	        long startTime = System.currentTimeMillis();

	        System.out.println("Press ENTER to stop");
	        sc.nextLine();
	        sc.close();
	        long endTime = System.currentTimeMillis();

	        long elapsedTime = endTime - startTime;
	        System.out.println("Elapsed Time (ms): " + elapsedTime);

	}

}
