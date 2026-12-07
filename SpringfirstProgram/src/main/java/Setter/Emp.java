package Setter;

public class Emp 
{
	private int employeeId; 
	private String employeeName; 
	private double salary; 
	private Dept department;
	
	public void setEmployeeId(int employeeId) 
	{
		this.employeeId = employeeId;
	}
	public void setEmployeeName(String employeeName) 
	{
		this.employeeName = employeeName;
	}
	public void setSalary(double salary) 
	{
		this.salary = salary;
	}
	public void setDepartment(Dept department) 
	{
		this.department = department;
	}
	
	public void displayEmplpyeeDetails()
	{
		System.out.println("Employee id:"+employeeId);
		System.out.println("Employee name:"+employeeName);
		System.out.println("Employee salry:"+salary);
		department.displayDepartmentDetails();
	}
	
	

}
