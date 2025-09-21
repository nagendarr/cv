import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	static void m1(int par1, int par2)
	{
		if(par1 % 2 == 0 && par2 % 2== 0)
		{
			System.out.print("One");
		}
		else
		{
			System.out.print("Zero");
		}
	}
	public static void main(String[] args)
	{
		m1(sc.nextInt(), sc.nextInt());
	}
}