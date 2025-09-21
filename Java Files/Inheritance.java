import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	static String sv = sc.nextInt();
	int iv = sc.nextInt();
	int m1(String st)
	{
		System.out.println(st);
		return sc.nextInt();
	}
}

class B extends A
{
	static byte bv = sc.nextByte();
	static boolean boolv = sc.nextBoolean();
	char cv = sc.next().charAt(1);
	String stvalue = sc.next();
	B(int ivalue)
	{
		System.out.println(ivalue);
		System.out.println("Hi");
	}
}

class C extends B
{
	static short svalue = sc.nextShort();
	char ch = sc.next().charAt(0);
}

class D extends C
{
	
}

class Main
{
	
}