package Task5List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStud 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task5List/applicationContext.xml");
		
		Student s = (Student) context.getBean("Student");
		s.displayStudentDetails();
	}

}
