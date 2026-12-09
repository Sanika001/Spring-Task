package Task8Autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class MainBattery_Mob 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
						new ClassPathXmlApplicationContext("Task8Autowire/application_Conn.xml");
				
		Mobile m = context.getBean("Mobile",Mobile.class);
		m.displaymobiledetails();
	}

}

