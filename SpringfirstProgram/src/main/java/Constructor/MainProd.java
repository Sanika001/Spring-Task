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
