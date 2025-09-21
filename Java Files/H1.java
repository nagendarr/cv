//1. Create JAVA Application where we have one class, it contains one non-static method like Display, which is going to return nothing and does not have any formal parameters, this method has to print any user-friendly message on the console while we invoke this method under the main method. (CallingMethod.java)

class A
{
	void display()
	{
		System.out.print("Hello User");
	}

	public static void main(String[] args)
	{
		A obj = new A();
		obj.display();
	}
}