//8. Create a java application where we have one class, it contains a non static method m1 having parameter float and returns nothing. A static method m2 having parameter integer returns nothing. A non static method m3 having parameter boolean returns nothing. Then invoke all these methods under main by providing dynamic inputs.

import java.util.Scanner;

class A
{
	Scanner sc = new Scanner(System.in);
	void m1(float fv)
	{
		System.out.println(fv);
	}
	static void m2(int iv)
	{
		System.out.println(iv);
	}
	void m3(Boolean bv)
	{
		System.out.println(bv);
	}
	public static void main(String[] args)
	{
		A obj = new A();
		obj.m1(obj.sc.nextFloat());
		m2(obj.sc.nextInt());
		obj.m3(obj.sc.nextBoolean());
	}
}