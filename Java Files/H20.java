import java.util.*;

class Main
{
	static Scanner sc = new Scanner(System.in);
	Main()
	{
		
	}
	
	Main(int iv, float fv)
	{
		System.out.print(iv + "," fv);
	}
	
	Main(byte bv, float fv, double dv)
	{
		System.out.print(bv + "," + fv + "," + dv);
	}
	
	int m1(String sv1) //default
	{
		System.out.print(sv1);
		return sc.nextInt();
	}
	boolean m2(float fv1) //double
	{
		System.out.print(fv1);
		return sc.nextBoolean();
	}
	float m3(char ch) //triple
	{
		System.out.print(ch);
		return sc.nextFloat();
	}
	public static void main(String[] args)
	{
	
	}
}