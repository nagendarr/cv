//create a java application with a class A, having static method m1 with parameter and return type non-static method m2 with parameter and returntype, static method m3 with parameter and returntype a non-static method m4 with parameter and returntype invoke all the methods under main method in a single statement.

import java.util.*;

class A
{	
	static Scanner sc = new Scanner(System.in);
	static char m1(String sv)
	{
		System.out.println(sv);
		return sc.next().charAt(0);
	}

	String m2(boolean bv)
	{
		System.out.println(bv);
		return sc.next();
	}
	
	static float m3(char cv)
	{
		System.out.println(cv);
		return sc.nextFloat();
	}
	
	byte m4(String sv, boolean bv, char cv)
	{
		System.out.println(sv + ", " + bv + ", " + cv);
		return sc.nextByte();
	}
	
	public static void main(String[] args)
	{
		A obj = new A();
		System.out.println(obj.m4(sc.next(), sc.nextBoolean(), sc.next().charAt()));	
	}
}