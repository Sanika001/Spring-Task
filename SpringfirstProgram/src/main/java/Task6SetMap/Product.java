package Task6SetMap;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Product 
{
	int productId;
	String productName;
	Set<String> availableColors;
	List<String> productFeatures;
	Map<String, Double> sizePrices;
	String[] availableBrands;
	
	public Product(int productId, String productName) 
	{
		this.productId = productId;
		this.productName = productName;
	}

	public void setAvailableColors(Set<String> availableColors)
	{
		this.availableColors = availableColors;
	}

	public void setProductFeatures(List<String> productFeatures) 
	{
		this.productFeatures = productFeatures;
	}

	public void setSizePrices(Map<String, Double> sizePrices)
	{
		this.sizePrices = sizePrices;
	}

	public void setAvailableBrands(String[] availableBrands) 
	{
		this.availableBrands = availableBrands;
	}
	
	public void displayProductDetails()
	{
		System.out.println("Product Id:"+productId);
		System.out.println("Product name:"+productName);
		
		System.out.println("\nAvailable Colors:");
		availableColors.forEach(System.out::println);
		
		System.out.println("\nProduct Features:");
		productFeatures.forEach(System.out::println);
		
		System.out.println("\nSize prices:");
		for(Map.Entry<String, Double> entry : sizePrices.entrySet())
		{
			System.out.println(entry);
		}
		
		System.out.println("\nAvailable Brands:");
		for(String brand : availableBrands)
		{
			System.out.println(brand);
		}
	}
	
	
	
	

}
