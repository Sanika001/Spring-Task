package Task13Debugging;

import java.util.Scanner;

public class MainArmstrong 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		int number = sc.nextInt();
		
		Armstrong obj = new Armstrong();
		
		if(obj.checkArmstrong(number))
		{
			System.out.println(number +" is an Armstrong Number");
		}
		else
		{
			System.out.println(number + " is not an Armstrong Number");
		}
		sc.close();
	}

}
