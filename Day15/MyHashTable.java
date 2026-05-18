package Day15PracticeProblems;

public class MyHashTable<K,V> {

	private final int SIZE = 10;
    private MyLinkedList<K, V>[] table;

    public MyHashTable() {
        table = new MyLinkedList[SIZE];
        for (int i = 0; i < SIZE; i++)
            table[i] = new MyLinkedList<>();
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % SIZE;
    }

    public void add(K key, V value) {
        int index = getIndex(key);
        MyMapNode<K, V> node = table[index].search(key);

        if (node == null)
            table[index].add(new MyMapNode<>(key, value));
        else
            node.value = value;
    }

    public V get(K key) {
        int index = getIndex(key);
        MyMapNode<K, V> node = table[index].search(key);
        return node == null ? null : node.value;
    }

    public void remove(K key) {
        int index = getIndex(key);
        table[index].remove(key);
    }

    public void display() {
        for (int i = 0; i < SIZE; i++)
            table[i].display();
    }
}
