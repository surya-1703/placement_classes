class Product {

    int productId;
    String name;
    double price;

    // Static variable
    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded!");
        System.out.println("Initial Tax: " + taxPercentage + "%");
        System.out.println();
    }

    // Constructor
    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Static method to change tax percentage
    static void changeTax(double newTax) {
        taxPercentage = newTax;
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: Rs." + price);
        System.out.println("Tax: " + taxPercentage + "%");
        System.out.println("Final Price: Rs." +
                           calculateFinalPrice(price));
        System.out.println();
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        // Creating product objects
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 3000);

        // Display products with initial tax
        System.out.println("PRODUCT DETAILS - INITIAL TAX 18%");
        System.out.println("--------------------------------");

        p1.display();
        p2.display();
        p3.display();

        // Revising tax percentage
        Product.changeTax(12.0);

        System.out.println("PRODUCT DETAILS - REVISED TAX 12%");
        System.out.println("--------------------------------");

        p1.display();
        p2.display();
        p3.display();

        // Calculate price without creating an object
        double finalPrice = Product.calculateFinalPrice(10000);

        System.out.println("Final price for Rs.10000: Rs." +
                           finalPrice);
    }
}