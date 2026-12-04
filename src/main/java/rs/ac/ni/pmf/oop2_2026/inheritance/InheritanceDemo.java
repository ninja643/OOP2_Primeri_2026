package rs.ac.ni.pmf.oop2_2026.inheritance;

public class InheritanceDemo
{
	public static void printInfos(A... objects)
	{
		for (A a : objects)
		{
			System.out.println("Before");
			a.printInfo();

			if (a instanceof B casted)
			{
				casted.increaseY();
				String hello = casted.sayHello("Pera");
				System.out.println(hello);
			}

			System.out.println("After");
			a.printInfo();
		}
	}

	public static void main(String[] args)
	{
		A a1 = new A(1, 3, 5);
//		a1.printInfo();

		B b3 = new B(30);
//		b3.printInfo();
//		b3.sayHello("John");

		A a2 = new B(2);

		printInfos(a1, b3, a2);
	}


}
