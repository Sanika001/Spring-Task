package Task7CollectionInjection;

import java.util.List;
import java.util.Set;
import java.util.Map;

public class ShoppingStore
{
    String storeName;

    List<Product> products;

    Set<String> paymentMethods;

    Map<String, Supplier> supplierDetails;

    public ShoppingStore(String storeName, List<Product> products,
            Set<String> paymentMethods, Map<String, Supplier> supplierDetails)
    {
        this.storeName = storeName;
        this.products = products;
        this.paymentMethods = paymentMethods;
        this.supplierDetails = supplierDetails;
    }

    public void displayStoreDetails()
    {
        System.out.println("===== SHOPPING STORE DETAILS =====");

        System.out.println("Store Name: " + storeName);

        System.out.println("\n===== PRODUCT DETAILS =====");

        for (Product product : products)
        {
            product.displayProduct();
            System.out.println();
        }

        System.out.println("===== PAYMENT METHODS =====");

        for (String payment : paymentMethods)
        {
            System.out.println(payment);
        }

        System.out.println("\n===== SUPPLIER DETAILS =====");

        for (Map.Entry<String, Supplier> entry : supplierDetails.entrySet())
        {
            System.out.println("\nProduct Category: " + entry.getKey());

            entry.getValue().displaySupplier();
        }

        System.out.println("\n===== TOTAL PRICE =====");

        System.out.println("Total Price: " + calculateTotalPrice());
    }

    public double calculateTotalPrice()
    {
        double total = 0;

        for (Product product : products)
        {
            total = total + product.price;
        }

        return total;
    }
}