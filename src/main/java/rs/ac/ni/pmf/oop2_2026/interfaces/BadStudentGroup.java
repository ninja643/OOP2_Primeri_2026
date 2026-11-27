package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.Iterator;
import java.util.List;

public class BadStudentGroup extends StudentGroup
{
	public BadStudentGroup(final List<Student> group)
	{
		super(group);
	}

//	@Override
//	public Iterator<Student> iterator()
//	{
//		return new StudentIterator(null);
//	}
}
