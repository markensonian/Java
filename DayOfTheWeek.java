/*
Charles Harless
Week 3 Exercise
DayOfTheWeek.java
 */
package unex.week3;

import java.util.Scanner;

public class DayOfTheWeek {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		System.out.print("Enter a month: ");
		int month = in.nextInt();

		System.out.print("Enter a day: ");
		int day = in.nextInt();

		System.out.print("Enter a year: ");
		int year = in.nextInt();

		in.close();

		int q = day;
		int m = month;
		int Y = year;

		if (month == 1) {
			m = 13;
			Y = Y - 1;
		}
		if (month == 2) {
			m = 14;
			Y = Y - 1;
		}

		int n = 13 * (m + 1);
		int c = n / 5;
		int Y4 = Y / 4;
		int num = q + c + Y + Y4 + 5;

		int weekday = (num % 7);

		String dayOfTheWeek = switch (weekday) {
		case 0: {
			yield "Sunday";
		}
		case 1: {
			yield "Monday";
		}
		case 2: {
			yield "Tuesday";
		}
		case 3: {
			yield "Wednesday";
		}
		case 4: {
			yield "Thursday";
		}
		case 5: {
			yield "Friday";
		}
		case 6: {
			yield "Saturday";
		}
		default: {
			yield "";
		}
		};
		System.out.println(dayOfTheWeek);

	}

}
