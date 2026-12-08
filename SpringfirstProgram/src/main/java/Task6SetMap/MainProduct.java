package Task6SetMap;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainProduct 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Task6SetMap/application_Context.xml");
		
		Product Bean = context.getBean("Product",Product.class);
		Bean.displayProductDetails();
	}

}
