package StaticNonStatic;

public class bank 
{
	//Static block
	static {
		System.out.println("Bank static block executed");
	}
	//Non static block
	{
		System.out.println("bank non-static block executed");
	}
	//Default Constructor
	public bank()
	{
		System.out.println("bank constructor executed");
	}
	//methods
	public void welcome()
	{
		System.out.println("welcome to SBI Bank");
	}
	public void openAccount()
	{
		System.out.println("Account Opened Successfully");
	}
	public void depositMoney()
	{
		System.out.println("Money Deposited Successfully");
	}
	public void withdrawMoney()
	{
		System.out.println("Money Withdrawn Successfully");
	}
	public void chechBalance()
	{
		 System.out.println("Balance Checked Successfully");
	}
	public void display()
	{
		openAccount();
		depositMoney();
		withdrawMoney();
		chechBalance();
	}
}
