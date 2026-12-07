package Setter;

public class Dept 
{
	private int departmentid;
	private String departmentname;
	
	public void setDepartmentid(int departmentid) 
	{
		this.departmentid = departmentid;
	}
	
	public void setDepartmentname(String departmentname) 
	{
		this.departmentname = departmentname;
	}
	
	public void displayDepartmentDetails()
	{
		System.out.println("Department id:"+departmentid);
		System.out.println("Department name:"+departmentname);
	}

}
