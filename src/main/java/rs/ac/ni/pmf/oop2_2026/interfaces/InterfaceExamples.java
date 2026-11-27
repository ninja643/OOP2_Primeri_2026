package rs.ac.ni.pmf.oop2_2026.interfaces;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InterfaceExamples
{
	public static void main(final String[] args)
	{
		final List<Student> studentGroup = new ArrayList<>();
		studentGroup.add(new Student(1, "Pera", 8.31));
		studentGroup.add(new Student(2, "Mika", 7.84));
		studentGroup.add(new Student(3, "Laza", 9.12));
		studentGroup.add(new Student(4, "Tasa", 8.31));

//		Collections.sort(studentGroup);
//
//		for (final Student student : studentGroup)
//		{
//			System.out.println(student.getName() + " : " + student.averageGrade);
//		}

		final StudentNameComparator nameComparator = new StudentNameComparator();
		final StudentAverageGradeComparator averageGradeComparator = new StudentAverageGradeComparator();

		studentGroup.sort(averageGradeComparator.reversed().thenComparing(nameComparator));
		for (final Student student : studentGroup)
		{
			System.out.println(student);
		}
	}

	public static void main1(final String[] args)
	{
		final StudentGroup studentGroup = new BadStudentGroup(List.of(
				new Student(1, "Pera"),
				new Student(2, "Mika")
		));

		studentGroup.add(new Student(3, "Laza"));

//		iterateGroup(studentGroup);

		final IntRange intRange = new IntRange(1, 10);

		for(final Integer v : intRange) {
			System.out.println(v);
		}

		for(final Integer v : intRange) {
			System.out.println(v);
		}

		for (final Double value : new DoubleRange(0, 1, 0.2))
		{
			System.out.println(value);
		}
	}

	public static void iterateGroup(final StudentGroup group)
	{
		System.out.println("Iterating group");

		int cnt = 0;

		for (final Student s : group)
		{
			cnt++;

			if (cnt > 1)
			{
				break;
			}

			System.out.println(s.getName());
		}

		System.out.println("Iterating again");

		for (final Student s : group)
		{
			System.out.println(s.getName());
		}
	}
}
