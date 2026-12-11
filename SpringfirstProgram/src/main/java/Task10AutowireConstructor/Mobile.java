package Task10AutowireConstructor;

public class Mobile 
{
	String mobileName;
	Battery samsungBattery;
	
	
	public Mobile(String mobileName, Battery samsungBattery) 
	{
		this.mobileName = mobileName;
		this.samsungBattery = samsungBattery;
	}
	
	void displayMobile()
	{
		System.out.println("Mobile Name:"+mobileName);
		samsungBattery.displayBattery();
	}
	
	

}
