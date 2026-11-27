package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.Iterator;

public class DoubleRange implements Iterable<Double>
{
	private final double min;
	private final double max;
	private final double step;

//	private DoubleRangeIterator iterator;

	public DoubleRange(final double min, final double max, final double step)
	{
		this.min = min;
		this.max = max;
		this.step = step;

//		iterator = new DoubleRangeIterator(min, max, step);
	}

	@Override
	public Iterator<Double> iterator()
	{
//		return iterator;
		return new DoubleRangeIterator(min, max, step);
	}

	private static class DoubleRangeIterator implements Iterator<Double>
	{
		private final double min;
		private final double max;
		private final double step;

		private double current;

		public DoubleRangeIterator(final double min, final double max, final double step)
		{
			this.min = min;
			this.max = max;
			this.step = step;
		}

		@Override
		public boolean hasNext()
		{
			return current <= max;
		}

		@Override
		public Double next()
		{
			final double result = current;
			current += step;
			return result;
		}
	}

}
