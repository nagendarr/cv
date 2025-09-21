//5. Create Java Application where we have one class it contains one non-static method m1 having a parameter integer and it is going to return an integer value and then, invoke this method under the main method by providing dynamic input. (Integral.java)

import java.util.*;

class A
{
	Scanner sc = new Scanner(System.in);
	int m1(int iv)
	{
	System.out.print(iv);
	return sc.nextInt();
	}

	public static void main(String[] args)
	{
	A obj = new A();
	obj.m1(obj.sc.nextInt());
	}
}