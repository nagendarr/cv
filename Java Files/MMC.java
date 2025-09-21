//2. Create a java application where we have one Mobile Manufacturing Company, they will design a respective branded mobile with specifications like RAM, ROM, OS Name, OS Version, Camera, Processor, Battery, Display Type, and price then, this mobile will be released into the wholesale market then the price has to increase, from here it will be released into the retail market again price has to increase then from here this mobile will be purchased by the customer, customer has to display all these values with updated price with respect to one user-defined method and then invoke display method under the main method. (Apple.java)

import java.util.*;

class MMC
{
	static Scanner sc = new Scanner(System.in);
	String MobRAM = "4GB";
	String MobROM = "64GB";
	String OSName = "FunTouch OS";
	String OSVersion = "12";
	String camera = "64px";
	String Battery = "5000MaH";
	String DisType = "Curved";
	double price = 50000;
}

class WC extends MMC
{
	double price = super.price + 5000;
}

class RM extends WC
{
	double price = super.price + 1000;
}

class Customer
{
	public static void main(String[] args)
	{
		RM obj = new RM();
		System.out.println(obj.MobRAM);
		System.out.println(obj.MobROM);
		System.out.println(obj.OSName);
		System.out.println(obj.OSVersion);
		System.out.println(obj.camera);
		System.out.println(obj.Battery);
		System.out.println(obj.DisType);
		System.out.println(obj.price);
	}
}