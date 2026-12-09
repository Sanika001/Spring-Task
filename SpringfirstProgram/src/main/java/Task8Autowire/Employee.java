package Task8Autowire;

public class Employee 
{
	int empid;
	String empname;
	Department dept;
	
	public void setEmpid(int empid) 
	{
		this.empid = empid;
	}
	public void setEmpname(String empname) 
	{
		this.empname = empname;
	}
	public void setDept(Department dept) 
	{
		this.dept = dept;
	}
	
	public void displayEmpdetails()
	{
		System.out.println("Employee id :"+empid);
		System.out.println("Employee name :"+empname);
		System.out.println("Departments :"+dept);
	}
	
	

}
