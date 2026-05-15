package Day13PracticeProblems;

import java.util.Arrays;

public class MaximumVarArgs {
	 public static <T extends Comparable<T>> T maximum(T... values) {
 
	        Arrays.sort(values);
	        return values[values.length - 1];
	    }

}
