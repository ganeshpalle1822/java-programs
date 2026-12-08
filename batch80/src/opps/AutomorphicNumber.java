package opps;

import java.util.Scanner;

public class AutomorphicNumber {

	public static boolean isAutomorphic(int number) {

		int square = number * number;
		int temp = number;

		while (temp > 0) {

			if (temp % 10 != square % 10) {
				return false;
			}

			temp = temp / 10;
			square = square / 10;
		}

		return true;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		if (sc.hasNextInt()) {

			int number = sc.nextInt();

			if (number < 0) {
				System.out.println("Please enter a positive number.");
			} else if (isAutomorphic(number)) {
				System.out.println(number + " is an Automorphic Number.");
			} else {
				System.out.println(number + " is not an Automorphic Number.");
			}

		} else {
			System.out.println("Invalid input! Please enter an integer.");
		}

		sc.close();
	}
}
