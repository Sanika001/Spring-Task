package Task8Autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainEmp_Dept 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task8Autowire/applicationContext.xml");
		
		Employee emp = context.getBean("Employee",Employee.class);
		emp.displayEmpdetails();
	}

}
