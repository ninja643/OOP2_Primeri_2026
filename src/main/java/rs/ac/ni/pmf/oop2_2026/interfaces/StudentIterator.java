package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.Iterator;
import java.util.List;

public class StudentIterator implements Iterator<Student>
{
	private final List<Student> students;

	private int currentIndex = 0;

	public StudentIterator(final List<Student> students)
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
