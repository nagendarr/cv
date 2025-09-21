import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	static int a = sc.nextInt();
	String sv = sc.next();
	public static void main(String[] args)
	{
	GlobalVars gv = new GlobalVars();
	System.out.print(gv.sv());
	}
}