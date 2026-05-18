package Day15PracticeProblems;

public class MyHashTableTest {
	
	public static void main(String[] args) {

        String phrase = "Paranoids are not paranoid because they are paranoid "
                + "but because they keep putting themselves deliberately "
                + "into paranoid avoidable situations";

        String[] words = phrase.toLowerCase().split(" ");
        MyHashTable<String, Integer> table = new MyHashTable<>();

        for (String word : words) {
            Integer count = table.get(word);
            table.add(word, count == null ? 1 : count + 1);
        }

        table.remove("avoidable");

        table.display();
    }


}
