package Task10AutowireConstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainCar_Engine 
{
	public static void main(String[] args) 
		{
			ApplicationContext context = 
					new ClassPathXmlApplicationContext("Task10AutowireConstructor/applicationConn.xml");
			
			Car c = context.getBean("Car",Car.class);
			c.displayCar();
		}

}
