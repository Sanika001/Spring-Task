<<<<<<< HEAD
package StaticNonStatic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainLibrary 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
			    new ClassPathXmlApplicationContext("StaticNonStatic/application_Context.xml");
		
				library l = (library) context.getBean("library");
				
				l.welcome();
				l.addBook();
				l.issueBook();
				l.returnBook();
				l.searchBook();
				
	}

}
=======
package StaticNonStatic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainLibrary 
{
	public static void main(String[] args) 
	{
		ApplicationContext context =
			    new ClassPathXmlApplicationContext("StaticNonStatic/application_Context.xml");
		
				library l = (library) context.getBean("library");
				
				l.welcome();
				l.addBook();
				l.issueBook();
				l.returnBook();
				l.searchBook();
				
	}

}
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
