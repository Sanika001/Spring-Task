package Constructor;

public class Employee 
{
	private int empid;
	private String empname;
	private double salary;
	private String department;
	
	public Employee(int empid, String empname, double salary, String department) 
	{
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
		this.department = department;
	}
	
	public void displayEmployeeDetails()
	{
		System.out.println("Employee id: "+empid);
		System.out.println("Employee name: "+empname);
		System.out.println("Employee salary: "+salary);
		System.out.println("Employee department: "+department);
	}
	
	

}
