package Task5List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainEmpp 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task5List/application_Context.xml");
		
		Employee e = (Employee) context.getBean("Employee");
		e.displayEmployeeDetails();
	}

}
