import java.util.*;

class Student
{
	static Scanner sc = new Scanner(System.in);
	String stu_name = sc.next();
	float stu_marks = sc.nextInt();
	long stu_mob = sc.nextLong();

	Student(String stu_name, float stu_marks, long stu_mobile)
	{
		System.out.println(stu_name);
		System.out.println(stu_marks);
		System.out.println(stu_mobile);
	}

	void display()
	{
		Student ss = new Student(sc.next(), sc.nextFloat(), sc.nextLong());
	}
	public static void main(String[] args)
	{
		Student sd = new Student(sc.next(), sc.nextFloat(), sc.nextLong());
		sd.display();
	}
}