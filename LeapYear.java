/*
Charles Harless
Week 3 Exercise
LeapYear.java
 */
package unex.week3;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.print("Enter a year: ");
		int year = in.nextInt();
		in.close();
		if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
			System.out.println(year + " is a leap year");
		} else {
			System.out.println(year + " is NOT a leap year");
		}
	}

}
