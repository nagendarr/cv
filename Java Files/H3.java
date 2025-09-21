//3. Create Java Application where we have one class, it contains one non-static method like Display having parameter boolean, it has to print the value of boolean and it is going to return nothing then invoke this method under the main method. (Google.java)

import java.util.*;

class A
{
	Scanner sc = new Scanner(System.in);
	void display(boolean bv)
	{
	System.out.print(bv);
	}
	public static void main(String[] args)
	{
	A obj = new A();
	obj.display(obj.sc.nextBoolean());
	}
}