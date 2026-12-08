package Task6SetMap;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainEmployee 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task6SetMap/application_Con.xml");
		
		Employee Bean = context.getBean("Employee",Employee.class);
		Bean.displayEmployeeDetails();
		
	}
}
