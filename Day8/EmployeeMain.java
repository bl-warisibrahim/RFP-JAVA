package Day8PracticeProblems;

public class EmployeeMain {

	public static void main(String[] args) {
		
	System.out.println("Welocome to Employee Wage Computation Program  ");
	
	EmployeeWageBuilder builder =new EmployeeWageBuilder("Amazon", 20, 20, 100);

    builder.computeEmployeeWage();
		
	}

}
