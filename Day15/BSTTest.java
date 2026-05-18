package Day15PracticeProblems;

public class BSTTest {
	public static void main(String[] args) {
		BinarySearchTree bst=new BinarySearchTree<>();
		
		bst.add(56);
		bst.add(30);
		bst.add(70);
        bst.add(22);
        bst.add(40);
        bst.add(11);
        bst.add(3);
        bst.add(16);
        bst.add(60);
        bst.add(95);
        bst.add(63);
        bst.add(65);

        System.out.println("Tree Size: " + bst.size());
        System.out.println("Search 63: " + bst.search(63));
	}

}
