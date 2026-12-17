
class ShoppingCart {

    // Instance variable
    String customerName;
    int cartProducts;

    // Static variable
    static int totalProducts = 0;

    // Constructor
    ShoppingCart(String customerName) {

        this.customerName = customerName;
        cartProducts = 0;
    }

    // Instance method
    void addProducts(int count) {

        cartProducts += count;
        totalProducts += count;
    }

    // Instance method
    void displayCart() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println();
    }

    // Static method
    static void displayTotalProducts() {

        System.out.println("Total Products in All Carts: " + totalProducts);
    }
}

public class OnlineShop {

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Priya");
        ShoppingCart c3 = new ShoppingCart("Kumar");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(4);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        ShoppingCart.displayTotalProducts();
    }
}
