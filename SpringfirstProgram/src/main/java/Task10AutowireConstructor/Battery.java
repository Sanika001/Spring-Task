package Task10AutowireConstructor;

public class Battery 
{
	int batteryCapacity;
	String batteryBrand;
	
	public Battery(int batteryCapacity, String batteryBrand) 
	{
		this.batteryCapacity = batteryCapacity;
		this.batteryBrand = batteryBrand;
	}
	
	void displayBattery()
	{
		System.out.println("Battery Capacity:"+batteryCapacity);
		System.out.println("Battery Brand:"+batteryBrand);
	}
	
	

}
