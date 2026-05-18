package Day15PracticeProblems;

public class MyLinkedList<K,V>{
	
	 private MyMapNode<K, V> head;

	    public MyMapNode<K, V> search(K key) {
	        MyMapNode<K, V> current = head;
	        while (current != null) {
	            if (current.key.equals(key))
	                return current;
	            current = current.next;
	        }
	        return null;
	    }
	    public void add(MyMapNode<K, V> node) {
	        if (head == null) {
	            head = node;
	            return;
	        }
	        node.next = head;
	        head = node;
	    }
	    public void remove(K key) {
	        if (head == null) return;

	        if (head.key.equals(key)) {
	            head = head.next;
	            return;
	        }

	        MyMapNode<K, V> current = head;
	        while (current.next != null) {
	            if (current.next.key.equals(key)) {
	                current.next = current.next.next;
	                return;
	            }
	            current = current.next;
	        }
	    }
	    
	    public void display() {
	        MyMapNode<K, V> current = head;
	        while (current != null) {
	            System.out.println(current.key + " : " + current.value);
	            current = current.next;
	        }
	    }



}
