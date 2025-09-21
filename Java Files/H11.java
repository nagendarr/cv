//11. Create a Java Application where we have one class, it contains methods like static m1 having parameter boolean which is going to return a boolean value, non-static method m2 having parameter character which is going to return character value. static method m3 having parameter double which is going to return a double value. non-static method m4 having parameter long which is going to return a long value. static method m5 having parameter float which is going to return float value non-static method m6 having parameter String which is going to return String value. then invoke all these methods under the main method by providing dynamic inputs. (Mixture.java)

import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	static boolean m1(Boolean bv)
	{
		System.out.println(bv);
		return sc.nextBoolean();
	}
	char m2(char ch)
	{
		System.out.println(ch);
		return sc.next().charAt(1);
	}
	static long m3(double dv)
	{
		System.out.println(dv);
		return sc.nextLong();
	}
	long m4(long lv)
	{
		System.out.println(lv);
		return sc.nextLong();
	}
	static float m5(float fv)
	{
		System.out.println(fv);
		return sc.nextFloat();
	}
	String m6(String sv)
	{
		System.out.println(sv);
		return sc.next();
	}

	public static void main(String[] args)
	{
		A obj = new A();
		m1(sc.nextBoolean());
		obj.m2(sc.next().charAt(1));
		m3(sc.nextDouble());
		obj.m4(obj.sc.nextLong());
		m5(obj.sc.nextFloat());
		obj.m6(obj.sc.next());
	}
}







