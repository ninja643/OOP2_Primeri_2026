package rs.ac.ni.pmf.oop2_2026.inheritance;

public class Rectangle extends Shape
{
	private final double _width;
	private final double _height;

	public Rectangle(final double width, final double height)
	{
		super("Rectangle");
		_width = width;
		_height = height;
	}

	@Override
	public double calculateArea()
	{
		return _width * _height;
	}
}
