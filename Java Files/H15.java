//15. Create a java application where we have one class, it contains the methods like nonstatic method m1 having a parameter string and it is going to return a float value, static method m2 having a parameter character and it is going to return a boolean value, nonstatic method m3 having a parameter integer and it is going to return double value, static method m4 having parameter boolean and it is going to return an integer value. then invoke m1 under m2, m2 under m3, m3 under m4, m4 under the main method by providing dynamic inputs.

import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	float m1(String sv)
	{
		System.out.println(sv);
		return sc.nextFloat();
	}
	static boolean m2(char cv)
	{
		System.out.println(cv);
		A obj1 = new A();	
		obj1.m1(sc.next());
		return sc.nextBoolean();
	}
	double m3(int iv)
	{
		System.out.println(iv);
		m2(sc.next().charAt(0));
		return sc.nextDouble();
	}
	static int m4(boolean bv)
	{
		System.out.println(bv);
		A obj = new A();
		obj.m3(sc.nextInt());
		return sc.nextInt();
	}

	public static void main(String[] args)
	{
		m4(sc.nextBoolean());
	}
}








