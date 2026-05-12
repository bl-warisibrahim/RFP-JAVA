package Day6PracticeProblems;

import java.util.Scanner;



public class VendingMachine {

    static int[] notes = {1000, 500, 100, 50, 10, 5, 2, 1};
    static int noteCount = 0;

    static void calculateNotes(int amount, int index) {

        if (amount == 0 || index == notes.length)
            return;

        int count = amount / notes[index];

        if (count > 0) {
            System.out.println(notes[index] + " Rs Notes : " + count);
            noteCount += count;
            amount = amount % notes[index];
        }

        calculateNotes(amount, index + 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter change amount: ");
        int amount = sc.nextInt();
        sc.close();
        calculateNotes(amount, 0);
        System.out.println("Minimum number of notes: " + noteCount);
    }
}
