<<<<<<< HEAD
package Setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStu 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Setter/applicationContext.xml");
		
		Student s = (Student) context.getBean("Student");
		
		s.displayDetails();
	}

}
=======
package Setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStu 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
				new ClassPathXmlApplicationContext("Setter/applicationContext.xml");
		
		Student s = (Student) context.getBean("Student");
		
		s.displayDetails();
	}

}
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
