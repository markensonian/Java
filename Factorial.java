/*
Charles Harless
Week 3 Exercise
Factorial.java
*/
package unex.week3;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		System.out.println("Welcome to the Factorial Calculator\n");

		// create the Scanner object
		Scanner in = new Scanner(System.in);

		// get an int from the user
		System.out.print("Enter an integer: ");
		int num = in.nextInt();

		// calculate the factorial of the number
		long factorial = 1;
		for (int i = 1; i <= num; i++) {
			factorial *= i;
		}

		// display the factorial
		System.out.println("The factorial of " + num + " is " + factorial + ".\n");

		in.close();
	}

}
