package Day4PracticeProblem;

public class SnakeAndLadderUC6UC7 {
	private static final int LADDER = 1;
	private static final int SNAKE = 2;

	public static void main(String[] args) {

        int player1Position = 0;
        int player2Position = 0;

        int NO_PLAY = 0, LADDER = 1, SNAKE = 2;
        int player = 1;

        while (player1Position != 100 && player2Position != 100) {

            int dieRoll = (int)(Math.random() * 6) + 1;
            int option = (int)(Math.random() * 3);

            if (player == 1) {

                player1Position = movePlayer(player1Position, dieRoll, option);
                if (option != LADDER)
                    player = 2;

            } else {

                player2Position = movePlayer(player2Position, dieRoll, option);
                if (option != LADDER)
                    player = 1;
            }
        }

        if (player1Position == 100)
            System.out.println("Player 1 Wins!");
        else
            System.out.println("Player 2 Wins!");
    }

    static int movePlayer(int position, int dieRoll, int option) {

        int newPosition = position;

        if (option == LADDER)
            newPosition += dieRoll;
        else if (option == SNAKE)
            newPosition -= dieRoll;

        if (newPosition >= 0 && newPosition <= 100)
            return newPosition;

        return position;
    }

}
