package Day11and12PracticeProblems;

public class Queue {
	Node front, rear;

    void enqueue(String card) {
        Node node = new Node(card);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }
    void display() {
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.card);
            temp = temp.next;
        }
    }

}
