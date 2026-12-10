package Task9BeanLifeCycle;

public class Printer 
{
	String printerName;
	String docName;
	
	public Printer(String printerName, String docName) 
	{
		this.printerName = printerName;
		this.docName = docName;
		
		System.out.println( "Printer Object Created");

	}
	
	
	public void init()
	{
		System.out.println("Printer is Ready");
	}
	
	public void printDocument()
	{
		System.out.println("Printer Name:"+printerName);
		System.out.println("Document Name:"+docName);
	}
	
	public void destroy()
	{
		System.out.println("Printer Switched Off");
	}
}
