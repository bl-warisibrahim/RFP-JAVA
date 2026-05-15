package Day14PracticeProblems;

public class StackLinkedList <T>{
	private StackNode<T> head;

    public void addAtStart(T data) {
        StackNode<T> node = new StackNode<>(data);
        node.next = head;
        head = node;
    }

    public T removeFromStart() {
        if (head == null) return null;
        T value = head.data;
        head = head.next;
        return value;
    }

    public T peek() {
        return head != null ? head.data : null;
    }

    public boolean isEmpty() {
        return head == null;
    }

}
