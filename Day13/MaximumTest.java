package Day13PracticeProblems;

public class MaximumTest<T extends Comparable<T>> {
	
	private T a;
    private T b;
    private T c;

    public MaximumTest(T a, T b, T c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public T testMaximum() {
        return MaximumGeneric.maximum(a, b, c);
    }

}
