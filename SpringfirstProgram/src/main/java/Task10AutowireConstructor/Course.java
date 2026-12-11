package Task10AutowireConstructor;

public class Course 
{
	String courseName;
	double courseFee;
	
	public Course(String courseName, double courseFee) 
	{
		this.courseName = courseName;
		this.courseFee = courseFee;
	}
	
	void displayCourse()
	{
		System.out.println("Course name:"+courseName);
		System.out.println("Course Fee:"+courseFee);
	}
	
}
