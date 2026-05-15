package Day13PracticeProblems;

public class MaximumTestClassDemo {
	
	public static void main(String[] args) {

        MaximumTest<Integer> intTest =
                new MaximumTest<>(9, 3, 1);
        System.out.println(intTest.testMaximum());

        MaximumTest<String> stringTest =
                new MaximumTest<>("Apple", "Peach", "Banana");
        System.out.println(stringTest.testMaximum());
    }

}
