class ShoppingCart {

    int customerId;
    String customerName;

    // Individual cart count
    int productCount = 0;

    // Common product count for all customers
    static int totalProducts = 0;

    // Constructor
    ShoppingCart(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    // Method to add products
    void addProducts(int count) {
        productCount += count;
        totalProducts += count;
    }

    // Display individual cart details
    void displayCart() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + productCount);
        System.out.println();
    }

    // Static method to display overall product count
    static void displayTotalProducts() {
        System.out.println("Total Products Added: " + totalProducts);
    }
}

public class ShoppingCartDemo {

    public static void main(String[] args) {

        // Creating customer objects
        ShoppingCart c1 = new ShoppingCart(101, "Arun");
        ShoppingCart c2 = new ShoppingCart(102, "Bala");
        ShoppingCart c3 = new ShoppingCart(103, "Charan");

        // Adding products to individual carts
        c1.addProducts(3);
        c1.addProducts(2);

        c2.addProducts(4);

        c3.addProducts(5);
        c3.addProducts(1);

        // Display individual cart details
        System.out.println("CUSTOMER CART DETAILS");
        System.out.println("----------------------");

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        // Display overall product count
        ShoppingCart.displayTotalProducts();
    }
}