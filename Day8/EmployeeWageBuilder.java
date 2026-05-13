package Day8PracticeProblems;

import java.util.ArrayList;

public class EmployeeWageBuilder {
	
	// --------- Class Variables---------
    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;

    // --------- Instance Variables ---------
    private String company;
    private int wagePerHour;
    private int maxWorkingDays;
    private int maxWorkingHours;

    private int totalEmpHours = 0;
    private int totalWorkingDays = 0;

    private ArrayList<Integer> dailyWages = new ArrayList<>();

    // --------- Constructor ---------
    public EmployeeWageBuilder(String company,
                               int wagePerHour,
                               int maxWorkingDays,
                               int maxWorkingHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    // --------- UC7: Class Method ---------
    public void computeEmployeeWage() {

        while (totalEmpHours < maxWorkingHours
                && totalWorkingDays < maxWorkingDays) {

            totalWorkingDays++;
            int empHours = getEmployeeHours();
            totalEmpHours += empHours;

            int dailyWage = empHours * wagePerHour;
            dailyWages.add(dailyWage);
        }

        int totalWage = totalEmpHours * wagePerHour;

        System.out.println("Company: " + company);
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalEmpHours);
        System.out.println("Total Wage: " + totalWage);
    }

    // --------- UC4: Switch Case ---------
    private int getEmployeeHours() {

        int empCheck = (int) (Math.random() * 3);

        switch (empCheck) {
            case IS_PART_TIME:
                return 8;
            case IS_FULL_TIME:
                return 8;
            default:
                return 0;
        }
    }

}
