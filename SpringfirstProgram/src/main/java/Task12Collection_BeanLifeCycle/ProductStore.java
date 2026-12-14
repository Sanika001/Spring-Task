package Task12Collection_BeanLifeCycle;

import java.util.Map;

public class ProductStore 
{
	String storeName;
	Map<String, Double> products;
    String[] categories;

    // Parameterized Constructor
    public ProductStore(String storeName, Map<String, Double> products, String[] categories)
    {
        this.storeName = storeName;
        this.products = products;
        this.categories = categories;
    }

    public void init()
    {
        System.out.println("Product store initialized successfully.");
    }

    public void displayProducts()
    {
        System.out.println("Store Name: " + storeName);

        for(Map.Entry<String, Double> entry : products.entrySet())
        {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Categories:");

        for(String c : categories)
        {
            System.out.println(c);
        }
    }

    public void destroy()
    {
        System.out.println("Product store closed successfully.");
    }
}

