import java.util.*;

class Main
{
	static Scanner sc = new Scanner(System.in);
	Main()
	{
		System.out.println("It's constructor 1, and no need to implement anything");
	}
	
	Main(String sv)
	{
		System.out.println(sv);
	}
	
	Main(int iv, float fv)
	{
		System.out.println(iv);
		System.out.println(fv);
	}
	
	Main(String sv1, int iv1, char cv)
	{
		System.out.println(sv1);
		System.out.println(iv1);
		System.out.println(cv);
	}
	public static void main(String[] args)
	{
		Main obj = new Main();
		Main obj1 = new Main(sc.next());
		Main obj2 = new Main(sc.nextInt(), sc.nextFloat());
		Main obj3 = new Main(sc.next(), sc.nextInt(), sc.next().charAt(1));
	}
}