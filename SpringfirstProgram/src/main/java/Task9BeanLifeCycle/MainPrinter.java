package Task9BeanLifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainPrinter 
{
	public static void main(String[] args) 
	{
		ClassPathXmlApplicationContext context =
				new ClassPathXmlApplicationContext("Task9BeanLifeCycle/application_Conn.xml");
		
		Printer p = context.getBean("Printer",Printer.class);
		p.printDocument();
		context.close();
	}

}
