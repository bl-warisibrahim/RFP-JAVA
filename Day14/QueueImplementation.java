package Day14PracticeProblems;
public class QueueImplementation<T> {

    private QueueLinkedList<T> list = new QueueLinkedList<>();

    public void enqueue(T data) {
        list.addAtEnd(data);
    }

    public T dequeue() {
        return list.removeFromStart();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
