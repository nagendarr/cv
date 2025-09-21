/*create a java application with a class calculator having 
A static method add with 2 integer parameters and returns addition of it own parameters and 
create a non-static method multiply with 2 integer parameters and returns multiplication of its own parameters and
create a static method subtraction with 2 integer parameters and returns subtraction of its own parameters and
create a static method division with 2 integer parameters and returns division of its own parameters 
(if denominator is zero, instead of performing division operation print a user friendly message like cannot perform division with zero denominator and return a default value 0)
invoke all the methods under main method using user choice utilizing dynamic inputs.
*/

import java.util.*;

class Calculator
{

	static Scanner sc = new Scanner(System.in);
	static int add(int a, int b)
	{
		System.out.println("the value of a is : " + a);
		System.out.println("the value of b is: " + b);
		return a+b;
	}
	int mul(int a, int b)
	{
		System.out.println("the value of a is: " + a);
		System.out.println("the value of b is: " + b);
		return a-b;
	}
	static int sub(int a, int b)
	{
		System.out.println("the value of a is: " + a);
		System.out.println("the value of b is: " + b);
		return a-b;
	}	
	static int div(int a, int b)
	{
		if(b == 0)
		{
			System.out.println("cannot perform division with zero denominator.");
			return 0;
		}
		System.out.println("the value of a is: " + a);
		System.out.println("the value of b is: " + b);
		return a/b;
	}
	
	public static void main(String[] args)
	{	
		Calculator cl = new Calculator();
		System.out.println("Welcome to Java Calculator");
		String button;
		
		switch(button = sc.next())
		{	
			
			case "Add":
				System.out.println(add(sc.nextInt(), sc.nextInt()));
				break;
			case "Mul":
				System.out.println(cl.mul(sc.nextInt(), sc.nextInt()));
				break;
			case "Sub":
				System.out.println(sub(sc.nextInt(), sc.nextInt()));
				break;
			case "Div":
				System.out.println(div(sc.nextInt(), sc.nextInt()));
				break;
		}
		System.out.println("Thank you for using");
	}
}