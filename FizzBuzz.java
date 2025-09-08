/*
Charles Harless
Week 3 Exercise
FizzBuzz.java
 */
package unex.week3;

public class FizzBuzz {

	public static void main(String[] args) {
		System.out.println("OPTION 1");
		for (int i = 1; i <= 50; i++) {
			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println("FizzBuzz");
			} else if (i % 3 == 0) {
				System.out.println("Fizz");
			} else if (i % 5 == 0) {
				System.out.println("Buzz");
			} else {
				System.out.println(i);
			}
		}

		System.out.println();
		System.out.println("OPTION 2");
		String str;
		for (int i = 1; i <= 50; i++) {
			str = "";
			if (i % 3 == 0) {
				str += "Fizz";
			}
			if (i % 5 == 0) {
				str += "Buzz";
			}
			if (str.isEmpty()) {
				str += i;
			}
			System.out.println(str);
		}

		System.out.println();
		System.out.println("OPTION 3");
		for (int i = 1; i <= 50; i++) {
			boolean flag = false;
			if (i % 3 == 0) {
				System.out.print("Fizz");
				flag = true;
			}
			if (i % 5 == 0) {
				System.out.print("Buzz");
				flag = true;
			}
			if (flag) {
				System.out.println();
			} else {
				System.out.println(i);
			}
		}

	}

}
