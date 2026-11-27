package rs.ac.ni.pmf.oop2_2026.interfaces;

public class Student implements Comparable<Student>
{
	int id;
	String name;
	double averageGrade;

	public Student(final int id, final String name)
	{
		this.id = id;
		this.name = name;
	}

	public Student(final int id, final String name, final double averageGrade)
	{
		this.id = id;
		this.name = name;
		this.averageGrade = averageGrade;
	}

	public int getId()
	{
		return id;
	}

	public void setId(final int id)
	{
		this.id = id;
	}

	public String getName()
	{
		return name;
	}

	public void setName(final String name)
	{
		this.name = name;
	}

	public double getAverageGrade()
	{
		return averageGrade;
	}

	public void setAverageGrade(final double averageGrade)
	{
		this.averageGrade = averageGrade;
	}

	@Override
	public int compareTo(final Student other)
	{
		if (other == null)
		{
			return 1;
		}

		if (averageGrade < other.averageGrade)
		{
			return -1;
		}

		if (averageGrade > other.averageGrade)
		{
			return 1;
		}

		return 0;
	}

	@Override
	public String toString()
	{
		return "Student{" +
				"id=" + id +
				", name='" + name + '\'' +
				", averageGrade=" + averageGrade +
				'}';
	}
}
