package Day13PracticeProblems;

public class MaximumString {
	  public static String maximum(String a, String b, String c) {

	        String max = a;

	        if (b.compareTo(max) > 0) max = b;
	        if (c.compareTo(max) > 0) max = c;

	        return max;
	    }

}
