package Task7CollectionInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClg_Faculty 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task7CollectionInjection/applicationContext.xml");
		
		College Bean = context.getBean("College",College.class);
		
		Bean.displaycollegeDetails();
		
		
	}

}
