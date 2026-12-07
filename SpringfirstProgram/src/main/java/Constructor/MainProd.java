<<<<<<< HEAD
package Constructor;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainProd 
{
	public static void main(String[] args) 
	{
		ClassPathXmlApplicationContext context =
				new ClassPathXmlApplicationContext("Constructor/application_context.xml");
		
		Product p = (Product) context.getBean("Product");
		p.displayProductDeatils();
		
	}

}
=======
package Constructor;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainProd 
{
	public static void main(String[] args) 
	{
		ClassPathXmlApplicationContext context =
				new ClassPathXmlApplicationContext("Constructor/application_context.xml");
		
		Product p = (Product) context.getBean("Product");
		p.displayProductDeatils();
		
	}

}
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
