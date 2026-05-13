package Day8PracticeProblems;

public class LineComparisonUC2 {
	
	public static void main(String[] args) {

        Line line1 = new Line(
                new Point(0, 0),
                new Point(2, 2)
        );

        Line line2 = new Line(
                new Point(0, 0),
                new Point(4, 4)
        );

        int result = line1.compareTo(line2);

        if (result == 0)
            System.out.println("Both lines are equal");
        else if (result < 0)
            System.out.println("Line 1 is shorter than Line 2");
        else
            System.out.println("Line 1 is longer than Line 2");
    }

}
