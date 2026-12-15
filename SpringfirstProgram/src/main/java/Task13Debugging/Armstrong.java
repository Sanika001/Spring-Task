package Task13Debugging;

public class Armstrong 
{
	public boolean checkArmstrong(int number)
	{
		int temp = number;
		int count = 0;
		int sum = 0;
		
		while(temp > 0)
		{
			count++;
			temp = temp / 10;
		}
		temp = number;
		
		while(temp > 0)
		{
			int digit = temp % 10;
			int power = 1;
			
			for(int i=1; i <= count; i++)
			{
				power = power * digit;
			}
			sum = sum +power;
			temp = temp /10;
		}
		return sum == number;
	}

}
