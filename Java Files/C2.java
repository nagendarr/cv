import java.util.*;

class Sample
{
	static Scanner sc = new Scanner(System.in);
	static char ch = sc.next().charAt(0);
	static
	{
		System.out.println("Static 1");
	}
	
	{
		System.out.println("Non-S 1");
	}
	
	static void m1()
	{
		System.out.println("Hello world");
	}
	static int m2(int iv)
	{
		System.out.println(iv);
		return sc.nextInt();
	}
	char m3(float fv)
	{
		System.out.println(fv);
		return sc.next().charAt(0);
	}
	
	Sample(int iv1, float fv2, char cv2)
	{
		System.out.println(iv1 + "," + fv2 + "," + cv2);
	}
	
	public static void main(String[] args)
	{
		Sample sam = new Sample(sc.nextInt(), sc.nextFloat(), sc.next().charAt(0));
		sam.m3(sc.nextFloat());
	}
}