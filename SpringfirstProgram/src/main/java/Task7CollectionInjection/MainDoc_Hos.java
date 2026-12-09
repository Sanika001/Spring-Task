package Task7CollectionInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainDoc_Hos 
{
	public static void main(String[] args) 
	{

	        ApplicationContext context =
	                new ClassPathXmlApplicationContext(
	                        "Task7CollectionInjection/application_Context.xml");

	        Hospital hospital = context.getBean("hospital",Hospital.class);

	        hospital.displayhospitaldetails();
	    }
}

