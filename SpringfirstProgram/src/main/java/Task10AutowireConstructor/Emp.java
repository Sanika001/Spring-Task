package Task10AutowireConstructor;

public class Emp 
{
	int empId;
	String empName;
	Dept dept;
	
	public Emp(int empId, String empName, Dept dept) 
	{
		this.empId = empId;
		this.empName = empName;
		this.dept = dept;
	}
	
	void displayEmployee()
	{
		System.out.println("Employee Id:"+empId);
		System.out.println("Employee Name:"+empName);
		dept.displayDepartment();
	}
	
	
	

}
