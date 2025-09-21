//6. Create Java Application where we have one class, it contains one static method like m2, having parameter String and it is going to return String value then invoke this method under main by providing dynamic input (W.java)

import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	static String m2(String sv)
	{
	System.out.println(sv);
	return sc.next();
	}
	public static void main(String[] args)
	{
	m2(sc.next());
	
	}

}