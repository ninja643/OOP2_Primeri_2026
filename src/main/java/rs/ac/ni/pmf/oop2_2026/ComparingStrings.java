package rs.ac.ni.pmf.oop2_2026;

public class ComparingStrings
{
	public static void main(String[] args)
	{
		String s1 = "abc";
		String s2 = new String("abc");

		System.out.println(s1);
		System.out.println(s2);

		if (s1.equals(s2))
		{
			System.out.println("Equal stirngs");
		}
		else
		{
			System.out.println("Not equal stirngs");
		}
	}
}
