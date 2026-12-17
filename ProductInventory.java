
class InventoryProduct {

    // Instance variables
    int productId;
    String productName;
    double price;

    // Static variable
    static double taxPercentage;

    // Static block
    static {

        taxPercentage = 18.0;

        System.out.println("Inventory System Loaded");
    }

    // Constructor
    InventoryProduct(int productId, String productName, double price) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Instance method
    void displayDetails() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Tax Percentage: " + taxPercentage + "%");

        System.out.println("Final Price: " +
                calculateFinalPrice(price));

        System.out.println();
    }

    // Static method to change tax
    static void changeTax(double newTax) {

        taxPercentage = newTax;

        System.out.println("Updated Tax: " + taxPercentage + "%");
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {

        return price + (price * taxPercentage / 100);
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        InventoryProduct p1 =
                new InventoryProduct(101, "Laptop", 50000);

        InventoryProduct p2 =
                new InventoryProduct(102, "Mobile", 20000);

        InventoryProduct p3 =
                new InventoryProduct(103, "Headphones", 3000);

        System.out.println("\nBefore Tax Revision");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Changing common tax percentage
        InventoryProduct.changeTax(12.0);

        System.out.println("\nAfter Tax Revision");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Calculating price without creating object
        System.out.println("Final Price for Rs.10000: " +
                InventoryProduct.calculateFinalPrice(10000));
    }
}
