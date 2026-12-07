package Task5List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainCust 
{
	public static void main(String[] args)
	{
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("Task5List/appli_Context.xml");
		
		
		Customer c = (Customer) context.getBean("Customer");
		c.displayCustomerdetails();
		
	}

}
