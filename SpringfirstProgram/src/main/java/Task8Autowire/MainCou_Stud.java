package Task8Autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainCou_Stud
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task8Autowire/application_Context.xml");
		
		Student stud = context.getBean("Student",Student.class);
		stud.displayStudentDetails();
	}

}
