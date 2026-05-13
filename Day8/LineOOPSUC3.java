package Day8PracticeProblems;

public class LineOOPSUC3 {
	public static void main(String[] args) {

        Point p1 = new Point(1, 2);
        Point p2 = new Point(4, 6);

        Point p3 = new Point(2, 3);
        Point p4 = new Point(5, 7);

        Line lineA = new Line(p1, p2);
        Line lineB = new Line(p3, p4);

        if (lineA.equals(lineB))
            System.out.println("Lines are equal");
        else
            System.out.println("Lines are not equal");

        int compare = lineA.compareTo(lineB);

        if (compare == 0)
            System.out.println("Lines have equal length");
        else if (compare < 0)
            System.out.println("Line A is smaller");
        else
            System.out.println("Line A is greater");
    }

}
