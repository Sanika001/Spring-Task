<<<<<<< HEAD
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
=======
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
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
