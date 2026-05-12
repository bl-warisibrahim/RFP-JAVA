package Day5BasicCoreProblems;

public class PowerOfTwo {

    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument.");
            System.out.println("Usage: java PowerOfTwo <N>");
            return;
        }

        int N;
        try {
            N = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + args[0] + "' is not a valid integer.");
            return;
        }

        // Check range: 2^31 would cause integer overflow in Java (int is 32-bit signed)
        if (N < 0 || N >= 31) {
            System.out.println("N must be between 0 and 30 inclusive (to avoid integer overflow).");
            return;
        }

        System.out.println("Powers of 2 from 2^0 to 2^" + N + ":");
        int power = 1;
        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + power);
            power *= 2;
        }
    }
}