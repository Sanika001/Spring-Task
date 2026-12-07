package Task5List;

import java.util.Set;

public class Employee 
{
	int empid;
	String empname;
	Set<String> skills;
	
	public void setEmpid(int empid) 
	{
		this.empid = empid;
	}
	public void setEmpname(String empname) 
	{
		this.empname = empname;
	}
	public void setSkills(Set<String> skills) 
	{
		this.skills = skills;
	}
	
	
	public void displayEmployeeDetails()
	{
		System.out.println("Employee id:"+empid);
		System.out.println("Employee name:"+empname);
		System.out.println("Technical skills");
		for(String skill : skills)
		{
			System.out.println(skill);
		}
	}
	
	

}
