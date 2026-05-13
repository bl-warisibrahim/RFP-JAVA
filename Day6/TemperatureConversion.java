package Day6PracticeProblems;

import java.util.Scanner;

public class TemperatureConversion {

	public static void main(String[] args) {
		
		

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter temperature value: ");
	        double temp = sc.nextDouble();

	        System.out.print("Convert to (C/F): ");
	        char choice = sc.next().charAt(0);
	        sc.close();
	        if (choice == 'C')
	            System.out.println("Celsius: " + Util.fahrenheitToCelsius(temp));
	        else
	            System.out.println("Fahrenheit: " + Util.celsiusToFahrenheit(temp));
	    }
}

