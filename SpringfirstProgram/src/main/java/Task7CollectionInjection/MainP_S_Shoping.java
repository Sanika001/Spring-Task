package Task7CollectionInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainP_S_Shoping 
{
	    public static void main(String[] args)
	    {
	        ApplicationContext context =
	                new ClassPathXmlApplicationContext("Task7CollectionInjection/application_Conn.xml");

	        ShoppingStore store =
	                (ShoppingStore) context.getBean("shoppingStore");

	        store.displayStoreDetails();

	        System.out.println("\n===== TOTAL PRICE OF ALL PRODUCTS =====");
	        System.out.println("Total Price: " + store.calculateTotalPrice());
	    }
	

}
