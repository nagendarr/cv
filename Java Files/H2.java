//2. Create JAVA Application where we have one class, it contains one non-static method like display, it contains one parameter like String, which is going to print the value of the string, this method is going to return nothing then, invoke this method under the main method. (S.java)

import java.util.*;

class A
{
	Scanner sc = new Scanner(System.in);
	void display(String sv)
	{
	System.out.print(sv);
	}
	public static void main(String[] args)
	{
	A obj = new A();
	obj.display(obj.sc.next());
	}
}