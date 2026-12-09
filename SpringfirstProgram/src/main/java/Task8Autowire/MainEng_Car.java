package Task8Autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainEng_Car 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
					new ClassPathXmlApplicationContext("Task8Autowire/applicationConn.xml");
			
		Car car = context.getBean("Car",Car.class);
		car.displayStudentDetails();
	}

}



