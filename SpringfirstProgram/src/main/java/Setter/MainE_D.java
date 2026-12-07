package Setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainE_D 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Setter/application_Context.xml");
		
		//Dept d = (Dept) context.getBean("Dept");
		Emp e = (Emp) context.getBean("Emp");
		
		e.displayEmplpyeeDetails();
	}

}
