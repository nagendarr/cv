import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	static int a = sc.nextInt();
	char ch = sc.next().charAt(0);
	void m1(String sv)
	{
		System.out.println(sv);
		System.out.println(this.ch);
	}
	String m2(int iv)
	{
		System.out.println(iv);
		this.m1(sc.next());
		return sc.next();
	}
	public static void main(String[] args)
	{
		A x = new A();
		x.m2(sc.nextInt());
	}
}