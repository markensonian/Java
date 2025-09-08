/*
Charles Harless
Week 2 Exercise
Convert Temperatures
 */
package unex.week2;

import java.text.NumberFormat;
import java.util.Scanner;

public class TemperatureConverter {

	public static void main(String[] args) {
		// display a welcome message
		System.out.println("Welcome to the Temperature Converter");
		System.out.println();

		// create the Scanner object
		Scanner in = new Scanner(System.in);

		// get Fahrenheit temperature from user
		System.out.print("Enter degrees in Fahrenheit: ");
		double fah = in.nextDouble();

		// convert Fahrenheit to Celsius
		double cel = (fah - 32) * 5 / 9;

		// format the Celsius output
		NumberFormat number = NumberFormat.getNumberInstance();
		number.setMaximumFractionDigits(2);
		String celString = number.format(cel);

		// display the result of the conversion
		System.out.println("Degrees in Celsius: " + celString + "\n");
		in.close();

	}

}
