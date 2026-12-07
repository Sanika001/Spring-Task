<<<<<<< HEAD
package StaticNonStatic;

public class library 
{
	//static block
	static 
	{
		System.out.println("library sttaic block excuted");
	}
	//Non static block
	{
		System.out.println("library non-sttaic block executed");
	}
	//default constructor
	public library()
	{
		System.out.println("library constructor executed");
	}
	//methods
	public void welcome()
	{
		System.out.println("welcome to central library");
	}
	public void addBook()
	{
		System.out.println("Book Added successfully");
	}
	public void issueBook()
	{
		System.out.println("Book issued successfully");
	}
	public void returnBook()
	{
		System.out.println("Book returned successfully");
	}
	public void searchBook()
	{
		System.out.println("Book found successfully");
	}
	//display
	public void display()
	{
		addBook();
		issueBook();
		returnBook();
		searchBook();
	}

}
=======
package StaticNonStatic;

public class library 
{
	//static block
	static 
	{
		System.out.println("library sttaic block excuted");
	}
	//Non static block
	{
		System.out.println("library non-sttaic block executed");
	}
	//default constructor
	public library()
	{
		System.out.println("library constructor executed");
	}
	//methods
	public void welcome()
	{
		System.out.println("welcome to central library");
	}
	public void addBook()
	{
		System.out.println("Book Added successfully");
	}
	public void issueBook()
	{
		System.out.println("Book issued successfully");
	}
	public void returnBook()
	{
		System.out.println("Book returned successfully");
	}
	public void searchBook()
	{
		System.out.println("Book found successfully");
	}
	//display
	public void display()
	{
		addBook();
		issueBook();
		returnBook();
		searchBook();
	}

}
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
