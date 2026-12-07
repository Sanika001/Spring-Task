<<<<<<< HEAD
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
=======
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
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
