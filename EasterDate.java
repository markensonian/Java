/*
Charles Harless
Week 2 Exercise
Calculate date of Easter given the year
 */
package unex.week2;

import java.util.Scanner;

public class EasterDate {

    public static void main(String[] args) {
    	// open Scanner for input
        Scanner in = new Scanner(System.in);

        // prompt user to input year
        System.out.print("Enter year: ");
        int year = in.nextInt();

        // close Scanner
        in.close();

        // calculate
        int y = year;
        int a = y % 19;
        int b = y / 100;
        int c = y % 100;
        int d = b / 4;
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int k = c / 4;
        int m = c % 4;
        int n = (32 + 2 * e + 2 * k - h - m) % 7;
        int p = (a + 11 * h + 22 * n) / 451;
        int r = (h + n - 7 * p + 114) / 31;
        int s = (h + n - 7 * p + 114) % 31;

        // print out when Easter occurs where r is the month and s+1 is the day of the month
        System.out.println("Easter: " + r + "/" + (s + 1) + "/" + y);
        
    }
}
