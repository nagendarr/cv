import java.util.Scanner;

class UserInput
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args)
	{
	byte bv = sc.nextByte();
	System.out.println(bv);
	short sv = sc.nextShort();
	System.out.println(sv);
	int iv = sc.nextInt();
	System.out.println(iv);
	long lv = sc.nextLong();
	System.out.println(lv);
	
	float fv = sc.nextFloat();
	System.out.println(fv);
	double dv = sc.nextDouble();
	System.out.println(dv);

	boolean bv = sc.nextBoolean();
	System.out.println(bv);

	char cv = sc.next().charAt(0);
	System.out.println(cv);
	String Sv = sc.next();
	System.out.println(Sv);

	}
}