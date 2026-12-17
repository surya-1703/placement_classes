class ElectricityBill {

    int consumerNumber;
    double unitsConsumed;

    // Common electricity rate
    static double pricePerUnit = 5.50;

    // Constructor
    ElectricityBill(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    // Static method to change electricity rate
    static void changeRate(double newRate) {
        pricePerUnit = newRate;
    }

    // Static method to calculate bill
    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    // Display consumer details
    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Price Per Unit: Rs." + pricePerUnit);
        System.out.println("Bill Amount: Rs." +
                           calculateBill(unitsConsumed));
        System.out.println();
    }
}

public class ElectricityBillingDemo {

    public static void main(String[] args) {

        // Creating consumer objects
        ElectricityBill c1 = new ElectricityBill(101, 100);
        ElectricityBill c2 = new ElectricityBill(102, 200);
        ElectricityBill c3 = new ElectricityBill(103, 300);

        // Initial electricity rate
        System.out.println("INITIAL ELECTRICITY RATE: Rs.5.50");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Revising electricity rate
        ElectricityBill.changeRate(6.50);

        System.out.println("REVISED ELECTRICITY RATE: Rs.6.50");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Calculating bill without creating an object
        double bill = ElectricityBill.calculateBill(150);

        System.out.println("Bill for 150 units: Rs." + bill);
    }
}