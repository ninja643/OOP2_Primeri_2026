package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.Comparator;

public class StudentAverageGradeComparator implements Comparator<Student>
{
	@Override
	public int compare(final Student o1, final Student o2)
	{
		return Double.compare(o1.getAverageGrade(), o2.getAverageGrade());
	}
}
