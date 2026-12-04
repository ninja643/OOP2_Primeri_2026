package rs.ac.ni.pmf.oop2_2026.inheritance;

public class B extends A
{
	private int t;

	public B()
	{
		super(1, 2, 3);
		t = 10;
	}

	public B(final int t)
	{
		//super(7, 8, 9);
		this();
		this.t = t;
	}

	public B(final int x, final int y, final int z)
	{
		super(x, y, z);
		t = 20;
	}

	@Override
	public void printInfo()
	{
		super.printInfo();
		System.out.println("t: " + this.t);
	}

	public String sayHello(String name)
	{
		return "Hello " + name;
	}
}
