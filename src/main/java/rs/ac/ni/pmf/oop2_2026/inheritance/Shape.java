package rs.ac.ni.pmf.oop2_2026.inheritance;

public abstract class Shape
{
	private final String name;

	public Shape(final String name)
	{
		this.name = name;
	}

	public String getName()
	{
		return name;
	}

	public String getShapeInfo()
	{
		return "Shape: " + name + "\nArea: " + calculateArea();
	}

	public abstract double calculateArea();
}
