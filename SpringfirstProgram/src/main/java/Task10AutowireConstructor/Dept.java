package Task10AutowireConstructor;

public class Dept 
{
	String DeptName;
	String location;
	
	
	
	public Dept(String deptName, String location) 
	{
		super();
		DeptName = deptName;
		this.location = location;
	}



	void displayDepartment()
	{
		System.out.println("Department Name:"+DeptName);
		System.out.println("Location:"+location);
	}

}
