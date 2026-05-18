package Day15PracticeProblems;

public class BinarySearchTree<T extends Comparable<T>> {

    private BinaryNode<T> root;
    private int size = 0;

    public void add(T key) {
        root = addRecursive(root, key);
        size++;
    }

    private BinaryNode<T> addRecursive(BinaryNode<T> node, T key) {
        if (node == null)
            return new BinaryNode<>(key);

        if (key.compareTo(node.key) < 0)
            node.left = addRecursive(node.left, key);
        else
            node.right = addRecursive(node.right, key);

        return node;
    }

    public boolean search(T key) {
        return searchRecursive(root, key);
    }

    private boolean searchRecursive(BinaryNode<T> node, T key) {
        if (node == null) return false;
        if (node.key.equals(key)) return true;

        return key.compareTo(node.key) < 0
                ? searchRecursive(node.left, key)
                : searchRecursive(node.right, key);
    }

    public int size() {
        return size;
    }
}

