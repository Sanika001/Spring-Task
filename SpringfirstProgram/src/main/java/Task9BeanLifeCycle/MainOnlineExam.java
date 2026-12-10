package Task9BeanLifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainOnlineExam 
{
	public static void main(String[] args) 
	{
		ClassPathXmlApplicationContext context =
				new ClassPathXmlApplicationContext("Task9BeanLifeCycle/application_Context.xml");
		
		OnlineExam oe = context.getBean("OnlineExam",OnlineExam.class);
		oe.startExam();
		context.close();
	}

}
