package Task10AutowireConstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainEmp_Dept 
{
	public static void main(String[] args) 
	{
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("Task10AutowireConstructor/applicationContext.xml");
		
		Emp e = context.getBean("Emp",Emp.class);
		e.displayEmployee();
	}
	

}
