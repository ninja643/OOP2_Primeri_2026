package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.Iterator;

public class IntRange implements Iterable<Integer>, Iterator<Integer>
{
	private int min;
	private int max;
    private int currentValue;

	public IntRange(final int min, final int max)
	{
		this.min = min;
		this.max = max;
		this.currentValue = min;
	}

	@Override
	public boolean hasNext()
	{
		return currentValue <= max;
	}

	@Override
	public Integer next()
	{
		return currentValue++;
	}

	@Override
	public Iterator<Integer> iterator()
	{
		return this;
	}
}
