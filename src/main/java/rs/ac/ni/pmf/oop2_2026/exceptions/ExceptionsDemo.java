package rs.ac.ni.pmf.oop2_2026.exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionsDemo
{
	public static void main(final String[] args)
	{
		final int x;
		final int y;

		try (final Scanner scanner = new Scanner(new FileReader("input.txt")))
		{
			x = readValue(scanner, 1);
			y = readValue(scanner, 2);
		}
		catch (final IllegalArgumentException | NullPointerException | ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Something went wrong");
			return;
		}
		catch (final FileNotFoundException e)
		{
			// Handle the exception
			System.out.println("File not found");
			return;
		}
		catch (final IOException e)
		{
			System.out.println("I/O Error happened");
			return;
		}
		catch (final BadDataException e)
		{
			System.out.println("Bad data for operand " + e.getIndex());
			return;
		}


		try
		{
			doTheWork(x, y);
		}
		catch (final BadOperationException e)
		{
			System.out.println(e.getMessage());
			return;
		}

		System.out.println("Done!");
	}

	private static int readValue(final Scanner scanner, final int index)
			throws BadDataException
	{
		try
		{
			return scanner.nextInt();
		}
		catch (final InputMismatchException e)
		{
			throw new BadDataException("Read value is not an integer", e, index);
		}
	}

	private static void doTheWork(final int x, final int y)
	{
		System.out.println("Computing sum...");
		computeSum(x, y);

		System.out.println("Computing quotient...");
		computeQuotient(x, y);
	}

	private static void computeSum(final int x, final int y)
	{
		if (x == 3)
		{
			throw new BadOperationException("Value 3 is not acceptable for first operand");
		}

		System.out.println(x + y);
	}

	private static void computeQuotient(final int x, final int y)
	{
		try
		{
			System.out.println(x / y);
		}
		catch (final ArithmeticException e)
		{
			throw new BadOperationException("Cannot divide by zero!");
		}
	}
}
