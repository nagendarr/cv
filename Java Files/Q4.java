import java.util.Scanner;

class OneTwoThree
{
	static Scanner sc = new Scanner(System.in);
	static int iv = sc.nextInt();
	int iv2 = sc.nextInt();	

	static int m1()
	{
		A obj1 = new A();
		int ivMul = iv*(obj1.iv2);
		if(ivMul%2 == 0)
		{
			return 1;
		}
			else if(ivMul%2 != 0)
		{
			return 2;
		}
			else
		{
			return 3;
		}
	}
	
	static String m2()
	{
		if(m1() == 1)
		{
			return "one";
		}
		else if(m1() == 2)
		{
			return "two";
		}
		else
		{
			return "three";
		}
	}
	
	public static void main(String[] args)
	{
		System.out.println(m1());
		System.out.println(m2());
		OneTwoThree obj = new OneTwoThree();
		System.out.println(obj.iv2);
	}

}