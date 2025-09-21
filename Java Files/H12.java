//12. Create one java application where we have one class it contains one non-static method m1 having parameter character and it is going to return a boolean value, invoke this method under main by providing dynamic input. (Priya.java)

import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	boolean m1(char cv)
	{
		System.out.println(cv);
		return sc.nextBoolean();
	}
	
	public static void main(String[] args)
	{
		A obj = new A();
		obj.m1(sc.next().charAt(0));
	}
}