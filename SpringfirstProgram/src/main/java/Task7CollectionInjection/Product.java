package Task7CollectionInjection;

public class Product
{
    int productId;
    String productName;
    double price;

    public void setProductId(int productId)
    {
        this.productId = productId;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public void displayProduct()
    {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }
}