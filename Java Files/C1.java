import java.util.*;

class Demo
{
	static Scanner sc = new Scanner(System.in);
	static int b = sc.nextInt();
	char ch = sc.next().charAt(1);
	Demo(float fv)
	{
		System.out.println(fv);
	}
	Demo(int iv, char cv)
	{
		System.out.println(iv + ", " + cv);
	}
	Demo(int iv1, float fv2, String sv)
	{
		System.out.println(iv1+ " " + fv2 + " " + sv);
	}
	public static void main(String[] args)
	{
		Demo dm = new Demo(sc.nextFloat());
		new Demo(sc.nextInt(), sc.next().charAt(1));
		new Demo(sc.nextInt(), sc.nextFloat(), sc.nextLine());
		System.out.print(b);
		System.out.print(dm.ch);
	}
}