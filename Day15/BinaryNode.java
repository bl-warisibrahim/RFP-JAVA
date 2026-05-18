package Day15PracticeProblems;

public class BinaryNode<T extends Comparable<T>> {
    T key;
    BinaryNode<T> left;
    BinaryNode<T> right;

    public BinaryNode(T key) {
        this.key = key;
    }
}
