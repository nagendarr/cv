import java.util.Scanner;

class M
{
    static Scanner sc = new Scanner(System.in);
    static int in = sc.nextInt();
    float fv = sc.nextFloat();
}

class E extends M
{
    static float fv = sc.nextFloat();
    int inv =sc.nextInt();
}

class Main
{
    
    public static void main(String[] args)
    {
        E ex = new E();
        System.out.println(ex.inv);
	System.out.println(ex.fv);
    }
}
