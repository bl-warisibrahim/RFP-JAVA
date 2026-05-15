package Day14PracticeProblems;

public class StackQueueTestMain {

    public static void main(String[] args) {

        System.out.println("STACK OPERATIONS");

        StackImplementation<Integer> stack = new StackImplementation<>();
        stack.push(70);
        stack.push(30);
        stack.push(56);

        while (!stack.isEmpty()) {
            System.out.println(stack.peek());
            stack.pop();
        }

        System.out.println("\nQUEUE OPERATIONS");

        QueueImplementation<Integer> queue = new QueueImplementation<>();
        queue.enqueue(56);
        queue.enqueue(30);
        queue.enqueue(70);

        while (!queue.isEmpty()) {
            System.out.println(queue.dequeue());
        }
    }
}

