package Task6SetMap;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStudent 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task6SetMap/applicationContext.xml");
		
		Student Bean = context.getBean("Student",Student.class);
		Bean.displayStudentdetails();
		
	}

}
