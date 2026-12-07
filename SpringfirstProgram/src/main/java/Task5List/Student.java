<<<<<<< HEAD
package Task5List;

import java.util.List;

public class Student 
{
	private int studentid;
	private String studentname;
	private List<String> courses;
	
	public void setStudentid(int studentid) 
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
=======
package Task5List;

import java.util.List;

public class Student 
{
	private int studentid;
	private String studentname;
	private List<String> courses;
	
	public void setStudentid(int studentid) 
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
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
