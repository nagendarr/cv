import java.util.*;

class Main
{
	static Scanner sc = new Scanner(System.in);
	Main(String emp_id, String emp_name, float emp_salary, String emp_designation, long emp_mob)
	{
		System.out.print(emp_id + "," + emp_name + "," + emp_salary + "," + emp_designation + "," + emp_mob);
	}
	public static void main(String[] args)
	{
		Main obj = new Main(sc.next(), sc.next(), sc.nextFloat(), sc.next(), sc.nextLong());
	}
}