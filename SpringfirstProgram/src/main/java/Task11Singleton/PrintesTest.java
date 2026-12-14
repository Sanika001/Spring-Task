
package Task11Singleton;

public class PrintesTest 
{
	public static void main(String[] args) 
	{
		//Getting the same Printer object
		Printer printer1 = Printer.getInstance();
		Printer printer2 = Printer.getInstance();
		Printer printer3 = Printer.getInstance();
		
		//calling printDocument()
		printer1.printDocument("Resume.pdf");
		printer2.printDocument("SalarySlip.pdf");
		printer3.printDocument("StudentReport.pdf");
		
		//Comparing references
		System.out.println("Printer1 == Printer2:"+(printer1 == printer2));
		System.out.println("Printer2 == Printer3:"+(printer2 == printer3));
		System.out.println("Printer1 == Printer3:"+(printer1 == printer3));

		//Displaying hash codes
		System.out.println("Printer1 HashCode: "+printer1.hashCode());
		System.out.println("Printer2 HashCode: "+printer2.hashCode());
		System.out.println("Printer3 HashCode: "+printer3.hashCode());

	}

}
