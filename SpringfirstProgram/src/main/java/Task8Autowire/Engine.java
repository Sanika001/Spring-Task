package Task8Autowire;

public class Engine 
{
	String engineType;
	int horsePower;
	
	public void setEngineType(String engineType) 
	{
		this.engineType = engineType;
	}
	public void setHorsePower(int horsePower) 
	{
		this.horsePower = horsePower;
	}
	
	@Override
	public String toString() 
	{
		return "Engine [engineType=" + engineType + ", horsePower=" + horsePower + "]";
	}
	
}
