package Day14PracticeProblems;

public class LinkedList<T> {
	protected Node<T> head;
    protected Node<T> tail;

    /* UC1: Add normally (append) */
    public void add(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) {
            head = tail = node;
            return;
        }
        tail.next = node;
        tail = node;
    }
    public void addAtStart(T data) {
        Node<T> node = new Node<>(data);
        node.next = head;
        head = node;
        if (tail == null) tail = node;
    }
    public void insertAfter(T key, T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(key)) {
                Node<T> node = new Node<>(data);
                node.next = current.next;
                current.next = node;
                if (current == tail) tail = node;
                return;
            }
            current = current.next;
        }
    }
    public T pop() {
        if (head == null) return null;
        T data = head.data;
        head = head.next;
        return data;
    }
    public T popLast() {
        if (head == null) return null;
        if (head == tail) {
            T data = head.data;
            head = tail = null;
            return data;
        }

        Node<T> current = head;
        while (current.next != tail)
            current = current.next;

        T data = tail.data;
        tail = current;
        tail.next = null;
        return data;
    }

    /* UC7: Search */
    public Node<T> search(T key) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(key))
                return current;
            current = current.next;
        }
        return null;
    }

    /* UC9: Delete by key */
    public boolean delete(T key) {
        if (head == null) return false;

        if (head.data.equals(key)) {
            head = head.next;
            return true;
        }

        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(key)) {
                current.next = current.next.next;
                if (current.next == null) tail = current;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /* UC9: Size */
    public int size() {
        int count = 0;
        Node<T> current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void display() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }


}
