package Task6SetMap;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee 
{
	int empId;
	String empName;
	Set<String> dept;
	List<String> projectName;
	Map<String, String> empRoles;
	String[] cretifications;
	
	public Employee(int empId, String empName) 
	{
		this.empId = empId;
		this.empName = empName;
	}

	public void setDept(Set<String> dept) 
	{
		this.dept = dept;
	}

	public void setProjectName(List<String> projectName) 
	{
		this.projectName = projectName;
	}

	public void setEmpRoles(Map<String, String> empRoles) 
	{
		this.empRoles = empRoles;
	}

	public void setCretifications(String[] cretifications) 
	{
		this.cretifications = cretifications;
	}
	
	public void displayEmployeeDetails()
	{
		System.out.println("Employee Id:"+empId);
		System.out.println("Employee Name:"+empName);
		
		System.out.println("\nDepartments:");
		dept.forEach(System.out::println);
		
		System.out.println("\nProject Names:");
		projectName.forEach(System.out::println);
		
		System.out.println("\nEmployee Roles:");
		for(Map.Entry<String, String> entry : empRoles.entrySet())
		{
			System.out.println(entry);
		}
		
		System.out.println("\nCertifications:");
		for(String cert : cretifications)
		{
			System.out.println(cert);
		}
	}
	
	

}
