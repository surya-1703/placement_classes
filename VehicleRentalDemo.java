class Vehicle {

    int registrationNumber;
    String vehicleType;

    // Static variable to maintain total vehicle count
    static int totalVehicles = 0;

    // Constructor
    Vehicle(int registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    // Static method to compare vehicle categories
    static void compareCategory(Vehicle v1, Vehicle v2) {

        if (v1.vehicleType.equalsIgnoreCase(v2.vehicleType)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Both vehicles belong to different categories.");
        }
    }

    // Static method to display total vehicle count
    static void displayCount() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    // Display vehicle details
    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }
}

public class VehicleRentalDemo {

    public static void main(String[] args) {

        // Creating vehicle objects
        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");
        Vehicle v4 = new Vehicle(104, "Truck");

        // Display vehicle details
        System.out.println("VEHICLE DETAILS");
        System.out.println("----------------");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        // Display total registered vehicles
        Vehicle.displayCount();

        // Compare vehicle categories
        System.out.println("\nCATEGORY COMPARISON");

        Vehicle.compareCategory(v1, v3);
        Vehicle.compareCategory(v1, v2);
    }
}