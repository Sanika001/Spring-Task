package Constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainEmp 
{
	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("Constructor/applicationContext.xml");
		
		Employee e = (Employee) context.getBean("emp");
		
		e.displayEmployeeDetails();
	}

}
