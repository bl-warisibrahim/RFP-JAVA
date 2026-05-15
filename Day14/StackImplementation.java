package Day14PracticeProblems;

public class StackImplementation<T> {

    private StackLinkedList<T> list = new StackLinkedList<>();

    public void push(T data) {
        list.addAtStart(data);
    }

    public T pop() {
        return list.removeFromStart();
    }

    public T peek() {
        return list.peek();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
