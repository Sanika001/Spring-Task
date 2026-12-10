package Task9BeanLifeCycle;

public class OnlineExam 
{
	String stuName;
	String subName;
	
	public OnlineExam()
	{
		System.out.println( "Online Exam Object Created");
	}

	public void setStuName(String stuName) 
	{
		this.stuName = stuName;
	}

	public void setSubName(String subName) 
	{
		this.subName = subName;
	}
	
	
	public void init()
	{
		System.out.println("Exam Environment Initialized");
	}
	
	
	public void startExam()
	{
		System.out.println("Student Name:"+stuName);
		System.out.println("Studnet Subject: "+subName);
	}
	
	public void destroy()
	{
		System.out.println("Exam Environment Closed");
	}
	
}
