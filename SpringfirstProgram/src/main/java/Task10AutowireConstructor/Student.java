package Task10AutowireConstructor;

public class Student 
{
	int studentId;
	String studentName;
    Course course;
    
    
    public Student(int studentId, String studentName, Course course) 
    {
		this.studentId = studentId;
		this.studentName = studentName;
		this.course = course;
    }
    
    void displayStudent()
    {
    	System.out.println("Student id:"+studentId);
    	System.out.println("Student Name:"+studentName);
    	course.displayCourse();
    }
}