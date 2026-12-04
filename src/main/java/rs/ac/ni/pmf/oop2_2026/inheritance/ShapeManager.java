package rs.ac.ni.pmf.oop2_2026.inheritance;

import java.util.ArrayList;
import java.util.List;

public class ShapeManager
{
	public static void main(String[] args)
	{
		final List<Shape> shapes = new ArrayList<>();
		shapes.add(new Circle(4.0));
		shapes.add(new Rectangle(2.0, 3.0));

		for (Shape shape : shapes)
		{
			System.out.println(shape.getShapeInfo());
		}

//		shapes.add(new Shape("Triangle"){
//
//			@Override
//			public double calculateArea()
//			{
//				return 0;
//			}
//		});
	}
}
