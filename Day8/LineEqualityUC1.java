package Day8PracticeProblems;

public class LineEqualityUC1 {
	public static void main(String[] args) {

        Line line1 = new Line(
                new Point(0, 0),
                new Point(4, 3)
        );

        Line line2 = new Line(
                new Point(1, 1),
                new Point(5, 4)
        );

        if (line1.equals(line2))
            System.out.println("Both lines are equal");
        else
            System.out.println("Both lines are not equal");
    }

}
