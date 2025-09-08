/*
Charles Harless
Week 2 Exercise
Calculate This calculates various mathematical formulas
 */
package unex.week2;

public class CalculateThis {

    public static void main(String[] args) {

    	// setup variables
    	int a = 13;
    	int b = 7;
    	double x = 17.4;
    	double y = 5.3;

    	// print out variables
        System.out.println("Variables:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        // calculate integer arithmetic and print out
        System.out.println("\nInteger Arithmetic:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // calculate floating point arithmetic and print out
        System.out.println("\nFloating Point Arithmetic:");
        double doubleSum = x + y;
        double doubleDifference = x - a;
        double doubleProduct = y * b;
        double doubleDivision = a / x;
        System.out.println("x + y = " + doubleSum);
        System.out.println("x - a = " + doubleDifference);
        System.out.println("y * b = " + doubleProduct);
        System.out.println("a / x = " + doubleDivision);

        // demonstrate casting and print out
        System.out.println("\nCasting Examples:");
        double doubleMultiply = b * x;
        int intMultiply1 = (int)(b * x);
        int intMultiply2 = b * (int)x;
        int intMultiply3 = (int)doubleMultiply;
        System.out.println("doubleMultiply = b * x = "+doubleMultiply);
        System.out.println("(int)doubleMultiply = "+intMultiply3);
        System.out.println("(int)(b * x) = "+intMultiply1);
        System.out.println("b * (int)x = "+intMultiply2);
        System.out.println("Math.round() = "+Math.round(doubleMultiply));

    }
}
