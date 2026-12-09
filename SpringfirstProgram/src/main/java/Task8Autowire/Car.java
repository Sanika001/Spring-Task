package Task8Autowire;

public class Car 
{
	String carname;
	double carprice;
	Engine engine;
	
	public void setCarname(String carname) 
	{
		this.carname = carname;
	}

	public void setCarprice(double carprice) 
	{
		this.carprice = carprice;
	}

	public void setEngine(Engine engine) 
	{
		this.engine = engine;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("Car Name: "+carname);
		System.out.println("car price :"+carprice);
		System.out.println("Engine:"+engine);
	}
		
}
