package Task11Singleton;

public class Printer 
{
	//private static variable
	private static Printer obj;
	
	//Private Constructor
	private Printer()
	{
		System.out.println("Printer object created successfully");
	}
	
	//public static method
	public static Printer getInstance()
	{
		if(obj ==  null)
		{
			obj = new Printer();
		}
		return obj;
	}
	
	//print document method
	public void printDocument(String documentName)
	{
		System.out.println("Printing document: "+documentName);
	}

}
