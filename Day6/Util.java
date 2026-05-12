package Day6PracticeProblems;

public class Util {
	/* ---------------- UC-2 Day Of Week ---------------- */
    public static int dayOfWeek(int d, int m, int y) {

        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;

        return d0;
    }

    /* ---------------- UC-3 Temperature Conversion ---------------- */
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    /* ---------------- UC-4 Monthly Payment ---------------- */
    public static double monthlyPayment(double P, int Y, double R) {

        double r = R / (12 * 100);
        int n = 12 * Y;

        return (P * r) / (1 - Math.pow(1 + r, -n));
    }

    /* ---------------- UC-5 Square Root (Newton’s Method) ---------------- */
    public static double sqrt(double c) {

        double epsilon = 1e-15;
        double t = c;

        while (Math.abs(t - c / t) > epsilon * t)
            t = (c / t + t) / 2;

        return t;
    }

    /* ---------------- UC-6 To Binary ---------------- */
    public static String toBinary(int n) {

        StringBuilder binary = new StringBuilder();

        for (int i = 31; i >= 0; i--) {
            int bit = (n >> i) & 1;
            binary.append(bit);
        }

        return binary.toString();
    }

}
