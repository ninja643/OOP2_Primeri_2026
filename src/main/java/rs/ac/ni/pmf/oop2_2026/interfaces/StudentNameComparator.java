package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.Comparator;

public class StudentNameComparator implements Comparator<Student>
{

	@Override
	public int compare(final Student o1, final Student o2)
	{
		if (o1 == null)
		{
			return o2 == null ? 0 : -1;
		}

		return o1.getName().compareToIgnoreCase(o2.getName());
	}
}
