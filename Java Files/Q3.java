import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	static int iv = sc.nextInt();
	double dv = sc.nextDouble();
	boolean bv = sc.nextBoolean();

	static void display()
	{
	A obj = new A();
	System.out.println(obj.dv);
	System.out.println(obj.bv);
	}

	public static void main(String[] args)
	{
	System.out.println(iv);
	display();	

	}
}
