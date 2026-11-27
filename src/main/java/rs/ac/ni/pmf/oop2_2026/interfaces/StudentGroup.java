package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentGroup implements Iterable<Student>
{
	private final List<Student> group;

	public StudentGroup(final List<Student> group)
	{
		this.group = (group == null) ?  new ArrayList<>() : new ArrayList<>(group);
	}

	public void add(final Student student)
	{
		group.add(student);
	}

	@Override
	public final Iterator<Student> iterator()
	{
		return new StudentGroupIterator(group);
	}

	private static class StudentGroupIterator implements Iterator<Student>
	{
		private final List<Student> students;
		private int currentIndex;

		public StudentGroupIterator(final List<Student> students)
		{
			this.students = students;
		}

		@Override
		public boolean hasNext()
		{
			return currentIndex < students.size();
		}

		@Override
		public Student next()
		{
			return students.get(currentIndex++);
		}
	}
}
