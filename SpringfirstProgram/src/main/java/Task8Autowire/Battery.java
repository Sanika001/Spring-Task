package Task8Autowire;

public class Battery 
{
	String batteryType;
	int capacity;
	
	public void setBatteryType(String batteryType) 
	{
		this.batteryType = batteryType;
	}
	public void setCapacity(int capacity) 
	{
		this.capacity = capacity;
	}
	
	@Override
	public String toString() 
	{
		return "Battery [batteryType=" + batteryType + ", capacity=" + capacity + "]";
	}
	
	
	
	
}
