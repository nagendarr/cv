import java.util.Scanner;

class A
{
	static Scanner sc = new Scanner(System.in);
	static void oPar(char ch)
	{
		System.out.println(ch);
	}
	static void tPar(int iv, float fv)
	{
		System.out.println(iv);
		System.out.println(fv);
	}
	static void thPar(int iiv, double dv, String sv)
	{
		System.out.println(iiv);
		System.out.println(dv);
		System.out.println(sv);
	}
	
	public static void main(String[] args)
	{
		oPar(sc.next().charAt(0));
		tPar(sc.nextInt(), sc.nextFloat());
		thPar(sc.nextInt(), sc.nextDouble(), sc.next());
	}
}