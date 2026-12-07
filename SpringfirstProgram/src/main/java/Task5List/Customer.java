package Task5List;

import java.util.List;
import java.util.Set;

public class Customer 
{
	int custid;
	String custname;
	List<String> products;
	Set<String> paymentMethods;

	public Customer(int custid, String custname, List<String> products, Set<String> paymentMethods)
	{
		this.custid = custid;
		this.custname = custname;
		this.products = products;
		this.paymentMethods = paymentMethods;
	}
	
	
	public void displayCustomerdetails()
	{
		System.out.println("Customer id:"+custid);
		System.out.println("Customet name:"+custname);
		
		System.out.println("Ordered products:");
		for(String product : products)
		{
			System.out.println(product);
		}
		
		System.out.println("payment methods:");
		for(String payment : paymentMethods)
		{
			System.out.println(payment);
		}
		
	}
	
	
}
