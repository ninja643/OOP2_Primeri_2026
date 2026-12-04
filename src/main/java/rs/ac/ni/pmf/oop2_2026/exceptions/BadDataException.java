package rs.ac.ni.pmf.oop2_2026.exceptions;

public class BadDataException extends Exception
{
	private final int _index;

	public BadDataException(
			final String message,
			final Throwable cause,
			final int index)
	{
		super(message, cause);
		_index = index;
	}

	public int getIndex()
	{
		return _index;
	}
}
