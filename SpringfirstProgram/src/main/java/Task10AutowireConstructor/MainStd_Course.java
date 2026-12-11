package Task10AutowireConstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStd_Course 
{
	public static void main(String[] args) 
	{
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("Task10AutowireConstructor/application_Context.xml");
		
		Student s = context.getBean("Student",Student.class);
		s.displayStudent();
	}

}
