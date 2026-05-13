package Day11and12PracticeProblems;

public class DeckOfCardsQueue {
	public static void main(String[] args) {

        String[] deck = new String[36];
        String[] suits = {"Clubs","Diamonds","Hearts","Spades"};
        String[] ranks = {"2","3","4","5","6","7","8","9","10"};

        int index = 0;
        for (String s : suits)
            for (String r : ranks)
                deck[index++] = r + " of " + s;

        Player[] players = new Player[4];
        for (int i = 0; i < 4; i++)
            players[i] = new Player();

        index = 0;
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 4; j++)
                players[j].cards.enqueue(deck[index++]);

        for (int i = 0; i < 4; i++) {
            System.out.println("Player " + (i + 1) + ":");
            players[i].cards.display();
            System.out.println();
        }
    }

}
