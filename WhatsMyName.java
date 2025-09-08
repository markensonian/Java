/*
Charles Harless
Week 2 Exercise
What's My Name prompts user for first and last name and then prints out name, length, and initials.
 */
package unex.week2;

import java.util.Scanner;

public class WhatsMyName {

    public static void main(String[] args) {
    	
    	// open Scanner for input
    	Scanner in = new Scanner(System.in);

        // prompt user for first and last name
        System.out.print("Enter your first name: ");
        String first = in.nextLine();
        System.out.print("Enter your last name: ");
        String last = in.nextLine();

        // close Scanner as we no longer need it
        in.close();
        
        System.out.println();

        // print out first and last name and number of characters
        int numFirst = first.length();
        System.out.println("Your first name is "+first+", which has "+numFirst+" characters.");
        System.out.println("Your last name is "+last+", which has "+last.length()+" characters.");

        // print out initials
        String initials = first.substring(0,1);
        initials += last.substring(0,1);
        System.out.println("Your initials are "+initials);

        //System.out.println("Your initials are "+first.charAt(0)+last.charAt(0));
        
    }
    
}