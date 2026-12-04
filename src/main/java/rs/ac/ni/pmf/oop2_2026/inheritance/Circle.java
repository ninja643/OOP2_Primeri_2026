package rs.ac.ni.pmf.oop2_2026.inheritance;

public class Circle extends Shape
{
	private final double _radius;

	public Circle(final double radius)
	{
		super("Circle");
		_radius = radius;
	}

	@Override
	public double calculateArea()
	{
		return Math.PI * _radius * _radius;
	}
}
