package Task5List;

import java.util.List;

public class Student 
{
	private Integer studentid;
	private String studentname;
	private List<String> courses;
	
	public void setStudentid(Integer studentid) 
	{
		this.studentid = studentid;
	}
	public void setStudentname(String studentname) 
	{
		this.studentname = studentname;
	}
	public void setCourses(List<String> courses) 
	{
		this.courses = courses;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("Student id:"+studentid);
		System.out.println("Stundent name:"+studentname);
		System.out.println("Enrolled Courses:");
		for(String course : courses)
		{
			System.out.println(course);
		}
	}

}
