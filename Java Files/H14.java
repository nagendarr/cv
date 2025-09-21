//14. Create a java application where we have one class, it contains one non-static method like m1 having a parameter integer and is going to return nothing, the nonstatic method m2 has a parameter string and it is going to return nothing, nonstatic method m3 has a parameter float and it returns nothing, nonstatic method m4 having parameter boolean and it is going to return nothing, nonstatic method m5 having parameter double and it returns nothing. then invoke m1 method under m2, m2 method under m3, m3 under m4, m4 under m5 and m5 under main method by providing dynamic input (Shashi.java)

import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	
	void m1(int iv)
	{
		System.out.println(iv);
	}
	void m2(String sv)
	{
		System.out.println(sv);
		m1(sc.nextInt());
	}
	void m3(float fv)
	{
		System.out.println(fv);
		m2(sc.next());
	}
	void m4(boolean bv)
	{
		System.out.println(bv);
		m3(sc.nextFloat());
	}
	void m5(double dv)
	{
		System.out.println(dv);
		m4(sc.nextBoolean());
	}

	public static void main(String[] args)
	{
		A obj = new A();
		obj.m5(sc.nextDouble());
	}
}