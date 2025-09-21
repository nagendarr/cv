//7. Create a Java Application where we have one class, it contains a non static method m1 having parameter String and returns nothing. A static method m2 having parameter integer and returns nothing. Both methods have to print the value of parameter. Then invoke both the methods under main method.

import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	void m1(String sv)
	{
	System.out.println(sv + ": String");
	}
	static void m2(int iv)
	{
	System.out.println(iv + ": Int");
	}
	public static void main(String[] args)
	{
	A obj = new A();
	obj.m1(obj.sc.next());
	m2(sc.nextInt());
	}
}