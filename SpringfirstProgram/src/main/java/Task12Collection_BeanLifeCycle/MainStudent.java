package Task12Collection_BeanLifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStudent 
{
	public static void main(String[] args) 
	{
		ClassPathXmlApplicationContext context = 
				new ClassPathXmlApplicationContext("Task12Collection_BeanLifeCycle/applicationContext.xml");
		
		Student s = context.getBean("Student",Student.class);
		s.displayDetails();
		context.close();
		
	}

}
