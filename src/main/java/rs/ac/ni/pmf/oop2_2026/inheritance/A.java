package rs.ac.ni.pmf.oop2_2026.inheritance;

public class A
{
	private final int x;
	protected int y;
	public int z;

//	public A()
//	{
//		this.x = 1;
//	}

	public A(final int x, final int y, final int z)
	{
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public int getX()
	{
		return x;
	}

	public int getY()
	{
		return y;
	}

	public int getZ()
	{
		return z;
	}

	public void printInfo()
	{
		System.out.println("-----------------");
		System.out.println("x: " + x + " y: " + y + " z: " + z);
	}

	public void increaseY()
	{
		y += 10;
	}
}
