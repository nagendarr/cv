//10. Create a Java Application where we have one class, it contains one nonstatic method m1 with parameter int and returns a boolean value, and a static method m2 with parameter float and returns a character value, then invoke both the methods under the main method by providing dynamic inputs.

import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	
	boolean m1(int iv)
	{
		System.out.println(iv);
		return sc.nextBoolean();
	}
	static char m2(float fv)
	{
		System.out.println(fv);
		return sc.next().charAt(0);
	}
	
	public static void main(String[] args)
	{
		A obj = new A();
		obj.m1(obj.sc.nextInt());
		m2(sc.nextFloat());
	}
}