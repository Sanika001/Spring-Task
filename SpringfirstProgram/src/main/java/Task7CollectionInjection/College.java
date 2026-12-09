package Task7CollectionInjection;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class College 
{
	String collegename;
	List<String> studentnames;
	Set<String> courses;
	Map<String, Faculty> facultydetails;
	
	public void setCollegename(String collegename) 
	{
		this.collegename = collegename;
	}
	
	public void setStudentnames(List<String> studentnames) 
	{
		this.studentnames = studentnames;
	}
	
	public void setCourses(Set<String> courses) 
	{
		this.courses = courses;
	}
	
	public void setFacultydetails(Map<String, Faculty> facultydetails) 
	{
		this.facultydetails = facultydetails;
	}

	public void displaycollegeDetails()
	{
		System.out.println("College name:"+collegename);
		
		System.out.println("\n------student details-------");
		for(String student : studentnames)
		{
			System.out.println(student);
		}
		System.out.println("\n=======course deatils======");
		for(String course : courses )
		{
			System.out.println(course);
		}
		System.out.println("\n=======Faculty details=======");
		for(Map.Entry<String, Faculty> entry : facultydetails.entrySet())
		{
			System.out.println("\nFaculty Role:"+entry.getKey());
			entry.getValue().displayfaculty();
		}
	}
	
}
