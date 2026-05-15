package Day14PracticeProblems;

public class SortedLinkedList <T extends Comparable<T>>
extends LinkedList<T>  {
	@Override
    public void add(T data) {
        Node<T> node = new Node<>(data);

        if (head == null || head.data.compareTo(data) > 0) {
            node.next = head;
            head = node;
            return;
        }

        Node<T> current = head;
        while (current.next != null &&
               current.next.data.compareTo(data) < 0) {
            current = current.next;
        }

        node.next = current.next;
        current.next = node;
    }

}
