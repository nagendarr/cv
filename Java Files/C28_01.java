import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	static boolean m1(int iv)
	{
		System.out.println(iv);
		return sc.nextBoolean();
	}
	String m2(double dv)
	{
		System.out.println(dv);
		return sc.next();
	}
	static void m3(boolean bv2, String sv2)
	{
		System.out.println(bv2);
		System.out.println(sv2);
	}
	
	public static void main(String[] args)
	{
		boolean b = m1(sc.nextInt());
		A x = new A();
		String s = x.m2(sc.nextDouble());
		m3(b, s);
	}
}

/*
psvm()
{
A x = new A();
m3(m1(sc.nextInt(), x.m2(sc.nextDouble());
}
*/
		