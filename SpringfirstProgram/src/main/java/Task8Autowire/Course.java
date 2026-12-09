package Task8Autowire;

public class Course 
{
	int courseid;
	String coursename;
	double courseFee;
	
	public void setCourseid(int courseid) 
	{
		this.courseid = courseid;
	}
	public void setCoursename(String coursename) 
	{
		this.coursename = coursename;
	}
	public void setCourseFee(double courseFee) 
	{
		this.courseFee = courseFee;
	}
	
	@Override
	public String toString() {
		return "Course [courseid=" + courseid + ", coursename=" + coursename + ", courseFee=" + courseFee + "]";
	}
	
	
	
	

}
