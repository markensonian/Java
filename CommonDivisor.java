/*
Charles Harless
Week 3 Exercise
CommonDivisor.java
*/
package unex.week3;

import java.util.Scanner;

public class CommonDivisor {

	public static void main(String[] args) {
		// display a welcome message
		System.out.println("Greatest Common Divisor Finder");
		System.out.println();

		// create the Scanner object
		Scanner in = new Scanner(System.in);

		System.out.print("Enter first number: ");
		int x = in.nextInt();
		System.out.print("Enter second number: ");
		int y = in.nextInt();

		int divisor = 0;

		// continue until x = 0
		while (x != 0) {
			// subtract x from y until y < x
			while (y >= x) {
				y -= x;
			}

			// swap the values of x and y
			divisor = x;
			x = y;
			y = divisor;
		}

		// display result
		System.out.println("Greatest common divisor: " + divisor);
		System.out.println();
		in.close();

	}

}
