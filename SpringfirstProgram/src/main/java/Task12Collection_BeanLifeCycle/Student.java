package Task12Collection_BeanLifeCycle;

import java.util.List;
import java.util.Set;

public class Student 
{
	int studentid;
	String studentName;
	List<String> courses;
	Set<String> skills;
	
	public Student()
    {
        super();
    }
	
	public Student(int studentid, String studentName, List<String> courses, Set<String> skills) 
	{
		this.studentid = studentid;
		this.studentName = studentName;
		this.courses = courses;
		this.skills = skills;
	}
	
	public void setStudentid(int studentid) 
	{
		this.studentid = studentid;
	}

	public void setStudentName(String studentName)
	{
		this.studentName = studentName;
	}

	public void setCourses(List<String> courses)
	{
		this.courses = courses;
	}

	public void setSkills(Set<String> skills) 
	{
		this.skills = skills;
	}

	void init()
	{
		System.out.println("Student bean initialized successfully.");
	}
	
	void displayDetails()
	{
		System.out.println("Studnet id:"+studentid);
		System.out.println("Student name:"+studentName);
		System.out.println("Student Course:"+courses);
		System.out.println("Student Skills:"+skills);
	}
	
	void destroy()
	{
		System.out.println( "Student bean destroyed successfully.");
	}
	

}
