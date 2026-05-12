package Day6PracticeProblems;

public class MonthlyPayment {
	public static void main(String[] args) {

        double P = Double.parseDouble(args[0]);
        int Y = Integer.parseInt(args[1]);
        double R = Double.parseDouble(args[2]);

        double payment = Util.monthlyPayment(P, Y, R);
        System.out.println("Monthly Payment: " + payment);
    }
}
