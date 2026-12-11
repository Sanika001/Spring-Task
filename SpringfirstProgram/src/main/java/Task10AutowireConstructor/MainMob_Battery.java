package Task10AutowireConstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainMob_Battery 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task10AutowireConstructor/application_Conn.xml");
		
		Mobile m = context.getBean("Mobile",Mobile.class);
		m.displayMobile();
	}
	

}
