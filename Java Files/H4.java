//4. Create a java application where we have one class it contains one non-static method display having a parameter integer, it has to print the value of an integer and which is going to return nothing then invoke this method under the main method by providing dynamic input. (R.java)

import java.util.*;

class A
{
	static Scanner sc = new Scanner(System.in);
	static void display(int iv)
	{
	System.out.print(iv);
	}
	
	public static void main(String[] args)
	{
	display(sc.nextInt());
	}
}