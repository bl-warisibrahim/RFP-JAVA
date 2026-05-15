package Day14PracticeProblems;

public class LinkedListTest {

    public static void main(String[] args) {

        System.out.println("UC1 – Simple Linked List");
        LinkedList<Integer> list = new LinkedList<>();
        list.add(56);
        list.add(30);
        list.add(70);
        list.display();

        System.out.println("UC2 – Add at Start");
        LinkedList<Integer> list2 = new LinkedList<>();
        list2.add(70);
        list2.addAtStart(30);
        list2.addAtStart(56);
        list2.display();

        System.out.println("UC4 – Insert 30 between 56 & 70");
        LinkedList<Integer> list3 = new LinkedList<>();
        list3.add(56);
        list3.add(70);
        list3.insertAfter(56, 30);
        list3.display();

        System.out.println("UC5 – Pop First");
        list3.pop();
        list3.display();

        System.out.println("UC6 – Pop Last");
        list.popLast();
        list.display();

        System.out.println("UC7 – Search 30");
        System.out.println(list.search(30) != null);

        System.out.println("UC8 – Insert 40 after 30");
        list2.insertAfter(30, 40);
        list2.display();

        System.out.println("UC9 – Delete 40 & Size");
        list2.delete(40);
        list2.display();
        System.out.println("Size: " + list2.size());

        System.out.println("UC10 – Sorted Linked List");
        SortedLinkedList<Integer> sorted = new SortedLinkedList<>();
        sorted.add(56);
        sorted.add(30);
        sorted.add(40);
        sorted.add(70);
        sorted.display();
    }
}
