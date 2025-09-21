//9. Create Java Application where we have one class it contains one non-static method m1 having parameters float and string, it has to print both values and it returns nothing, one static method m2 having parameters boolean and long, has to print both values and it returns nothing, one non-static method m3 having parameters character and integer, it has to print both values and it returns nothing then invoke all these methods under the main by providing dynamic inputs. (Mixed.java)

import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	void m1(float fv, String sv)
	{
		System.out.println("float: " + fv + "," + "string: " + sv);
	}
	static void m2(boolean bv, long lv)
	{
		System.out.println("Boolean: " + bv + "," + "long: " + lv);
	}
	void m3(char ch, int iv)
	{
		System.out.println("Char: " + ch + "," + "Int: " + iv);
	}
	
	public static void main(String[] args)
	{
	A obj = new A();
	obj.m1(obj.sc.nextFloat(), obj.sc.next());
	m2(obj.sc.nextBoolean(), obj.sc.nextLong());
	obj.m3(obj.sc.next().charAt(1), obj.sc.nextInt());
	}
	
}