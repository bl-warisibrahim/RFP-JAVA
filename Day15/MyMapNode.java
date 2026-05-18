package Day15PracticeProblems;

public class MyMapNode<K,V> {
	public K key;
	public V value;
	
	public MyMapNode<K,V> next;
	
	public MyMapNode(K key, V Value) {
		this.key=key;
		this.value=value;
		this.next=null;
	}

}
