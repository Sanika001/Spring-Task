<<<<<<< HEAD
package Constructor;

public class Product 
{
	int productid;
	String productName;
	double price;
	int quantity;
	

	public Product(int productid, String productName, double price, int quantity) 
	{
		this.productid = productid;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public double calculateTotalAmount()
	{
		return price * quantity;
	}
	
	public void displayProductDeatils()
	{
		System.out.println("Product id:"+productid);
		System.out.println("product name:"+productName);
		System.out.println("product price:"+price);
		System.out.println("product Quantity:"+quantity);
		System.out.println("Total amount:"+calculateTotalAmount());
	}

}
=======
package Constructor;

public class Product 
{
	int productid;
	String productName;
	double price;
	int quantity;
	

	public Product(int productid, String productName, double price, int quantity) 
	{
		this.productid = productid;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public double calculateTotalAmount()
	{
		return price * quantity;
	}
	
	public void displayProductDeatils()
	{
		System.out.println("Product id:"+productid);
		System.out.println("product name:"+productName);
		System.out.println("product price:"+price);
		System.out.println("product Quantity:"+quantity);
		System.out.println("Total amount:"+calculateTotalAmount());
	}

}
>>>>>>> 337d470c5028d9f6d54c74b91395b2d75b00e70d
