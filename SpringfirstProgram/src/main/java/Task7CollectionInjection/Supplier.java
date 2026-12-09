package Task7CollectionInjection;

public class Supplier
{
    int supplierId;
    String supplierName;
    String location;

    public void setSupplierId(int supplierId)
    {
        this.supplierId = supplierId;
    }

    public void setSupplierName(String supplierName)
    {
        this.supplierName = supplierName;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public void displaySupplier()
    {
        System.out.println("Supplier ID: " + supplierId);
        System.out.println("Supplier Name: " + supplierName);
        System.out.println("Location: " + location);
    }
}