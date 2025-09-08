/*
Charles Harless
Week 3 Exercise
DiceRoller.java
*/
package unex.week3;

import java.util.Scanner;

public class DiceRoller {

	public static void main(String[] args) {
		// display a welcome message
		System.out.println("Dice Roller");
		System.out.println();

		// create the Scanner object
		Scanner sc = new Scanner(System.in);

		// start the dice rolling
		System.out.print("Roll the dice? (y/n): ");
		String choice = sc.nextLine();

		// continue until choice isn't equal to "y" or "Y"
		while (choice.equalsIgnoreCase("y")) {
			int die1 = (int) (Math.random() * 6) + 1;
			int die2 = (int) (Math.random() * 6) + 1;
			int total = die1 + die2;

			System.out.println();
			System.out.println("Die 1: " + die1);
			System.out.println("Die 2: " + die2);
			System.out.println("Total: " + total);

			switch (total) {
			case 2 -> System.out.println("Snake eyes!");
			case 12 -> System.out.println("Boxcars!");
			}
			System.out.println();

			// see if the user wants to continue
			System.out.print("Roll the dice? (y/n): ");
			choice = sc.nextLine();
		}

		sc.close();
	}

}