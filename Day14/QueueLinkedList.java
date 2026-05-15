package Day14PracticeProblems;

public class QueueLinkedList<T> {

    private StackNode<T> head;
    private StackNode<T> tail;

    public void addAtEnd(T data) {
        StackNode<T> node = new StackNode<>(data);
        if (head == null) {
            head = tail = node;
            return;
        }
        tail.next = node;
        tail = node;
    }

    public T removeFromStart() {
        if (head == null) return null;
        T value = head.data;
        head = head.next;
        if (head == null) tail = null;
        return value;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
