package Task8Autowire;

public class Mobile 
{
	String mobname;
	double mobprice;
	Battery battery;
	
	public void setMobname(String mobname) 
	{
		this.mobname = mobname;
	}
	public void setMobprice(double mobprice) 
	{
		this.mobprice = mobprice;
	}
	public void setBattery(Battery battery) 
	{
		this.battery = battery;
	}
	
	public void displaymobiledetails()
	{
		System.out.println("Mobile Name: "+mobname);
		System.out.println("Mobile price :"+mobprice);
		System.out.println("Battery:"+battery);
	}
}
