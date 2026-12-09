package Task8Autowire;

public class Student 
{
	int stuid;
	String stuname;
	Course course;
	
	public void setStuid(int stuid) 
	{
		this.stuid = stuid;
	}
	public void setStuname(String stuname) 
	{
		this.stuname = stuname;
	}
	public void setCourse(Course course) 
	{
		this.course = course;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("Studnet id:"+stuid);
		System.out.println("Studnet name:"+stuname);
		System.out.println("Courses :"+course);
	}
	
	
	

}
