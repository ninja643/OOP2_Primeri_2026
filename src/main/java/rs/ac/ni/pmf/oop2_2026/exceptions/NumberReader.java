package rs.ac.ni.pmf.oop2_2026.exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NumberReader
{
	public static void main(final String[] args)
	{
		final Scanner scanner = new Scanner(System.in);
		boolean success = false;

		do {
			try {
				System.out.println("Enter an integer: ");
				final int number = scanner.nextInt();
				System.out.println("You've entered: " + number);
				success = true;
				scanner.close();
			} catch (final InputMismatchException e) {
				System.out.println("Please enter an integer. " + e.getMessage());
				scanner.nextLine();
			}
		} while (!success);
	}
}
