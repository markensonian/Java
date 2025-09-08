/*
 * Assignment: Programming Assignment #4
 * Title: CBNRPGame
 * FileName: *CBNRPGame.java
 * Author: Markenson Delkhaste
 */
/*Scanner=data type/class name
 * scanner=variable name
 * new instance of the Scanner class that reads input from the keyboard (i.e., standard input).
 * private static: only from inside the class
 * -1 otherwise it'd be 0 to 4
 * while (choice < 1 || choice > 5) { : keeps looping until valid response
 */
package unex.hw;

import java.util.Scanner;
import java.util.Random;

public class CBNRPGame {
	public static void main1(String[] args) {
}// TODO Auto-generated method stub
		    private static final String[] choices = {"Cowboy", "Bear", "Ninja", "Pirate", "Robot"};
		    private static int userWins = 0;
		    private static int computerWins = 0;
		    private static Scanner scanner = new Scanner(System.in);
		    private static Random random = new Random();

		    public static void main(String[] args) {
		        playGame();
		    }

		    public static void playGame() {
		        System.out.println("Cowboy – Bear – Ninja – Pirate – Robot Game");

		        int round = 1;
		        while (round <= 5) {
		            boolean validRound = playRound(round);
		            if (validRound) {
		                round++;
		            }
		        }

		        // Final result
		        System.out.println("\nFinal Results");
		        System.out.println("You won " + userWins + " rounds. Computer won " + computerWins + " rounds.");
		        if (userWins > computerWins) {
		            System.out.println("*** You Win! ***");
		        } else if (computerWins > userWins) {
		            System.out.println("*** Computer Wins! ***");
		        } else {
		            System.out.println("*** It's a Tie Game! ***");
		        }
		    }

		    public static boolean playRound(int roundNumber) {
		        System.out.println("\nRound #" + roundNumber);
		        System.out.print("Please enter your choice (1-5): ");

		        int userChoice;
		        try {
		            userChoice = Integer.parseInt(scanner.nextLine());
		            if (userChoice < 1 || userChoice > 5) throw new Exception();
		        } catch (Exception e) {
		            System.out.println("Invalid input. Please enter a number from 1 to 5.");
		            return false;
		        }

		        int computerChoice = random.nextInt(5) + 1;

		        System.out.println("Computer picked " + choices[computerChoice - 1] + ". You picked " + choices[userChoice - 1] + ".");

		        int winner = checkWinner(userChoice, computerChoice);

		        if (winner == 1) {
		            System.out.println(choices[userChoice - 1] + " beats " + choices[computerChoice - 1] + ". You win!");
		            userWins++;
		            return true;
		        } else if (winner == 2) {
		            System.out.println(choices[computerChoice - 1] + " beats " + choices[userChoice - 1] + ". Computer wins!");
		            computerWins++;
		            return true;
		        } else {
		            System.out.println("There is a Tie! Please choose again.");
		            return false; // repeat round
		        }
		    }

		    public static int checkWinner(int userSelect, int computerSelect) {
		        // Tie
		        if (userSelect == computerSelect) {
		            return 3;
		        }

		        // What each choice beats
		        int[][] winsAgainst = {
		            {2, 4}, // Cowboy beats Bear, Pirate
		            {3, 4}, // Bear beats Ninja, Pirate
		            {1, 5}, // Ninja beats Cowboy, Robot
		            {5, 3}, // Pirate beats Robot, Ninja
		            {1, 2}  // Robot beats Cowboy, Bear
		        };

		        for (int beat : winsAgainst[userSelect - 1]) {
		            if (beat == computerSelect) {
		                return 1; // user wins
		            }
		        }

		        return 2; // computer wins
		    }
		    {

	}

}
