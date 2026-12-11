package Task10AutowireConstructor;

public class Engine 
{
	String engineType;
	int horsePower;
	
	public Engine(String engineType, int horsePower) 
	{
		this.engineType = engineType;
		this.horsePower = horsePower;
	}
	void displayEngine()
	{
		System.out.println("Engine Type: "+engineType);
	    	System.out.println("Horse Power:"+horsePower);
	}

}
