//13. Create a java application where we have one class it contains one nonstatic method m1 having the parameter String and is going to return an integer value, and a static method m2 having the parameter boolean and it is going to return a float value, a non-static method m3 having parameter character and it is going to return a double value, then invoke all these methods under the main by providing dynamic inputs for both parameters and return types. (Blah.java)

import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	int m1(String sv)
	{
		System.out.println(sv);
		return sc.nextInt();
	}
	static float m2(boolean bv)
	{
		System.out.println(bv);
		return sc.nextFloat();
	}
	double m3(char ch)
	{
		System.out.println(ch);
		return sc.nextDouble();
	}
	
	public static void main(String[] args)
	{
		A obj = new A();
		obj.m1(sc.next());
		m2(sc.nextBoolean());
		obj.m3(sc.next().charAt(0));
	}

}