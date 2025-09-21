/*
create a java application with a class bank, having balance non-static variable balance with some balance amount and non-static method withdraw with parameter as a withdrawal amount it has to return string like withdrawal Success (or) withdrawal fail based on the function and create a non-static method deposit with parameter as deposit amount and returns String like deposit success or deposit failed based on the function and create a non-static method check balance without any parameters and returns existing balance amount invoke all three methods under main method by providing dynamic inputs at user choice with infinite loop until user exit from the application.
*/

import java.util.*;

class BankApplication
{
	static Scanner sc = new Scanner(System.in);
	int balance = 5000;
	
	String withdraw(int withdrawal)
	{
		if(withdraw == success)
		{

			return withdrawalSuccess;
		}
		else
		{

		return withdrawalFail;
		}
	}

	String deposit(int depositAmount)
	{
		if(deposit == success)
		{
		
			return depositSuccess;
		}
		else
		{
			
			return depositFails;
		}
	}


	int checkBalance(int Balance)
	{

		return balance;
	}
	public static void main(String[] args)
	{
		BankApplication ba = new BankApplication();
		
		
	}
}