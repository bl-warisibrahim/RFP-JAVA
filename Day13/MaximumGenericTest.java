package Day13PracticeProblems;

public class MaximumGenericTest {
	public static <T extends Comparable<T>> T maximum(T a, T b, T c) {

        T max = a;

        if (b.compareTo(max) > 0) max = b;
        if (c.compareTo(max) > 0) max = c;

        printMax(max);
        return max;
    }

    public static <T> void printMax(T max) {
        System.out.println("Maximum Value: " + max);
    }

}
